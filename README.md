## What is Better With Crucibles?
![A crucible](src/main/resources/icon.png)

**Better With Crucibles** is a light-weight mod for *Better Than Adventure!* (BTA!) that adds a functional Crucible block, largely inspired by its **[Better Than Wolves](https://wiki.btwce.com/view/Crucible)** equivalent. To get it working, you need a few things:
* A hot, constantly lit fire underneath your Crucible. Can be under Netherrack or a Brazier.
* Nether Coal, as a source of fuel.
* Some patience

## What does the Crucible do?
When you insert a valid tool, item, or piece of armor into the Crucible, it will slowly melt it down, outputting the materials used to create it, thus allowing you to recycle old, no-longer-needed items like buckets, clocks, etc. back into usable materials!

## Does it work with modded items?
\* *Mostlys!*

You can add an item not listed + its output inside of the generated config file, or modify existing behaviors to manually add compatibility with any other mod.
To do so, go to `betterwithcrucibles_recipes.json` (after you run the mod) and add an item, and what it should output + its count after the  `"recipes"` object. I find it easiest to just add anything new to the top of the list; ordering doesn't necessarily matter here.
```
...
  "recipes": {
    "modname:block/block_itemname": [
      {
        "item": "minecraft:item/ingot_steel_crude",
        "count": 3
      },
      {
        "item": "modname:item/itemname",
        "count": 5
      }
    ],
    "minecraft:item/armor_chestplate_diamond": [
      {
        "item": "minecraft:item/diamond",
        "count": 8
      },
      {
        "item": "modname:item/thingthataddsontothediamondchestplaterecipeandalsohasaprettylongname",
        "count": 1
      }
    ],
...
```
You can, of course, add things to the bottom, but just remember to ditch the comma once you finish adding your stuff.
```
...
    "minecraft:item/armor_boots_chainmail": [
      {
        "item": "minecraft:item/chainlink",
        "count": 4
      }
    ],
    "minecraft:item/armor_wolf_chainmail": [
      {
        "item": "minecraft:item/chainlink",
        "count": 7
      }
    ]
    "modname:block/block_itemname": [
      {
        "item": "minecraft:item/ingot_steel_crude",
        "count": 3
      },
      {
        "item": "modname:item/itemname",
        "count": 5
      }
    ],
    "minecraft:item/armor_chestplate_diamond": [
      {
        "item": "minecraft:item/diamond",
        "count": 8
      },
      {
        "item": "modname:item/thingthataddsontothediamondchestplaterecipeandalsohasaprettylongname",
        "count": 1
      }
    ]
  }
}
```

For some examples using other non-affiliated mods, see the "addons" that I made/balanced in [redirect to the page here]. You can add them to your `betterwithcrucibles_recipes.json` file where-ever you like.


## Multiplayer support?
I haven't tested it yet. It may work, it may not work, I genuinely have no clue.
Unfortunately, I'm not able to reliably test multiplayer if it *is* broken, but it certainly isn't off the table for a future release if that is the case.
