Almost. The pickaxe tag and the ore size are both fixed now, and every JSON file is valid. One thing is still in the wrong place:

The ore's loot table still isn't in blocks. It's at
loot_table/creative_ore.json
and needs to be in
loot_table/blocks/creative_ore.json
Until you move it, Creative Ore won't drop Raw Creative Ore.

For your texture maker: a picture on its own isn't enough. creative_ingot, creative_nugget and raw_creative_ore also need a model JSON file in models/item/, and they don't have one yet. You can add those now, and they'll start working as soon as the PNGs go into textures/item/. Each one looks like this, with only the name changed:

json
{
  "parent": "minecraft:item/generated",
  "textures": { "layer0": "applied_everything:item/creative_ingot" }
}

Your texture maker needs to make these files:

textures/item/creative_ingot.png
textures/item/creative_nugget.png
textures/item/raw_creative_ore.png
textures/block/creative_ore.png

All four should be 16×16 PNGs with lowercase names.

The Creative Core is still set to the charm slot. That's fine if you've decided to keep it there