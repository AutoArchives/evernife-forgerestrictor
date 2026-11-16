package br.com.finalcraft.finalforgerestrictor.minecraft.command;

import br.com.finalcraft.evernifecore.api.common.commandsender.FCommandSender;
import br.com.finalcraft.evernifecore.api.common.player.FPlayer;
import br.com.finalcraft.evernifecore.commands.finalcmd.annotations.Arg;
import br.com.finalcraft.evernifecore.commands.finalcmd.annotations.FinalCMD;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginManager;
import br.com.finalcraft.evernifecore.fancytext.FancyText;
import br.com.finalcraft.evernifecore.locale.FCLocale;
import br.com.finalcraft.evernifecore.locale.LocaleMessage;
import br.com.finalcraft.evernifecore.locale.LocaleType;
import br.com.finalcraft.evernifecore.minecraft.util.FCItemUtils;
import br.com.finalcraft.evernifecore.minecraft.util.McTextMetrics;
import br.com.finalcraft.evernifecore.pageviewer.PageViewer;
import br.com.finalcraft.evernifecore.ranking.CachePolicy;
import br.com.finalcraft.evernifecore.ranking.RankedList;
import br.com.finalcraft.evernifecore.util.FCCommandUtil;
import br.com.finalcraft.evernifecore.util.FCTextUtil;
import br.com.finalcraft.finalforgerestrictor.common.PermissionNodes;
import br.com.finalcraft.finalforgerestrictor.common.restricteditem.RestrictionType;
import br.com.finalcraft.finalforgerestrictor.minecraft.FinalForgeRestrictorBukkitPlugin;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.restricteditem.RestrictedItem;
import br.com.finalcraft.finalforgerestrictor.minecraft.config.settings.FFResSettings;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.stream.Collectors;


@FinalCMD(
        aliases = {"finalforgerestrictor","forgerestrictor","forgerestrict", "fres"}
)
public class CMDForgeRestrict {

    @FCLocale(lang = LocaleType.PT_BR, text = "§4§l ▶ §cEsse item [${item_name}] já está restrito!")
    @FCLocale(lang = LocaleType.EN_US, text = "§4§l ▶ §cThis item [${item_name}] is already restricted!")
    public static LocaleMessage THIS_ITEM_IS_ALREADY_RESTRICTED;

    @FCLocale(lang = LocaleType.PT_BR, text = "§4§l ▶ §cSe você quer sobrescrever esse item, [CliqueAqui]!", hover = "Clique aqui para Sobrescrever!")
    @FCLocale(lang = LocaleType.EN_US, text = "§d§l ▶ §eIf you wanna Override this item, [ClickHere]!", hover = "Click here to Override!")
    public static LocaleMessage IF_YOU_WANNA_OVERRIDE_CLICK_HERE;

    @FinalCMD.SubCMD(
            subcmd = {"addHand"},
            locales = {
                    @FCLocale(lang = LocaleType.PT_BR, text = "Adiciona o item da mão à alista específicada!"),
                    @FCLocale(lang = LocaleType.EN_US, text = "Add HeldItem to the specified restricted items list!"),
            },
            permission = PermissionNodes.COMMAND_ADDHAND
    )
    public void addHand(FPlayer player, ItemStack heldItem,
                        @Arg("<>") RestrictionType restrictionType,
                        @Arg("[Range]") Integer range,
                        @Arg.Flag(value = "--exact", locales = {
                                @FCLocale(lang = LocaleType.PT_BR, text = "Casa também a durabilidade do item, não só o material"),
                                @FCLocale(lang = LocaleType.EN_US, text = "Match the item durability too, not only the material"),
                        }) Boolean exact) {
        if (range == null){
            range = restrictionType.getDefaultRange();
        }

        RestrictedItem restrictedItem = FFResSettings.getRestrictedItem(heldItem);

        if (restrictedItem != null){
            THIS_ITEM_IS_ALREADY_RESTRICTED
                    .addPlaceholder("item_name", restrictedItem.serialize())
                    .send(player);

            Integer finalRange = range;
            RestrictedItem finalRestrictedItem = restrictedItem;
            IF_YOU_WANNA_OVERRIDE_CLICK_HERE
                    .setClickCommand(FCCommandUtil.dynamicCommand(FinalForgeRestrictorBukkitPlugin.get().getPluginData(), () -> {
                        FFResSettings.removeRestrictedItem(finalRestrictedItem.getItemStack());
                        addHand(player, heldItem, restrictionType, finalRange, exact);
                    }))
                    .send(player);
            return;
        }

        restrictedItem = new RestrictedItem(
                heldItem,
                heldItem.getType(),
                heldItem.getDurability() == 0 && !Boolean.TRUE.equals(exact) ? null : heldItem.getDurability(),
                range,
                restrictionType
        );

        FFResSettings.addRestrictedItem(restrictedItem);

        player.sendMessage("§a§l(+)§r§2 [" + restrictionType.getKey() + "]: " + restrictedItem.serialize());
    }

    @FinalCMD.SubCMD(
            subcmd = {"list"},
            locales = {
                    @FCLocale(lang = LocaleType.PT_BR, text = "Lista todos os itens restritos!"),
                    @FCLocale(lang = LocaleType.EN_US, text = "List all restricted items!"),
            },
            permission = PermissionNodes.COMMAND_LIST
    )
    public void list(FCommandSender sender, @Arg("<>") RestrictionType restrictionType, @Arg(value = "[Page]", context = "[0:*]") Integer page) {
        List<RestrictedItem> restrictedItems = FFResSettings.RESTRICTED_ITEMS.values().stream()
                .filter(restrictedItem -> restrictedItem.getType() == restrictionType)
                .collect(Collectors.toList());

        RankedList<RestrictedItem> rankedList = RankedList.anonymous(RestrictedItem.class)
                .source(() -> restrictedItems)
                .unlimitedEntries()
                .cache(CachePolicy.none())
                //no orderBy: the list keeps the order the config file gives it. ${value} would then
                //answer with the entry itself, so the serialized form is declared explicitly.
                .addValue("value", RestrictedItem::serialize)
                .addValue("item_localized_name", restrictedItem -> FCItemUtils.getLocalizedName(restrictedItem.getItemStack()))
                .addValue("remove_item_command", restrictedItem -> FCCommandUtil.dynamicCommand(FinalForgeRestrictorBukkitPlugin.get().getPluginData(), () -> {
                    FFResSettings.removeRestrictedItem(restrictedItem.getItemStack());
                    list(sender, restrictionType, page);//List this page again, recalculating supplier!
                }))
                .build();

        PageViewer.of(rankedList)
                .setFormatHeader(FCTextUtil.alignCenter(McTextMetrics.INSTANCE, " §a§l[§c§lFinal.§bForgeRestrictor§a§l]§r ", "§e§m-§r") + "\n")
                .setFormatLine(
                        FancyText.of("§7#  ${number}:  ")
                                .append("§c[Remove]").setHover("§cClick Here to Remove this Restricted Item!").setClickCommand("${remove_item_command}")
                                .append("§a ${value}").setHover("${item_localized_name}")
                )
                .build()
                .send(page, sender);
    }

    @FinalCMD.SubCMD(
            subcmd = {"reload"},
            locales = {
                    @FCLocale(lang = LocaleType.PT_BR, text = "Recarrega o Plguin!"),
                    @FCLocale(lang = LocaleType.EN_US, text = "Reloads the Plguin!")
            },
            permission = PermissionNodes.COMMAND_RELOAD
    )
    public void reload(FCommandSender sender){
        ECPluginManager.reloadPlugin(sender, FinalForgeRestrictorBukkitPlugin.get().getPluginData());
    }

}
