package mhswr.lumina;

import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;

public class ModToolMaterials {
    public static final ToolMaterial LUMINA_TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            2031,
            1.0F,
            4.0F,
            15,
            ItemTags.NETHERITE_TOOL_MATERIALS
    );
}