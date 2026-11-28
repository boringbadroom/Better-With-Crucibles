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

Snippet:
```
"recipes": {
    "minecraft:item/armor_helmet_iron": [
      {
        "item": "minecraft:item/ingot_iron",
        "count": 5
      }
    ],
    "examplemod:item/example_helmet_tier": [
      {
        "item": "examplemod:item/tier",
        "count": 5
      }
    ],
    "minecraft:item/coal": [
      {
        "item": "minecraft:item/diamond",
        "count": 64
      }
    ],
```

I am not entirely against writing compatibility for other mods like **[MoonMoonMoon](https://modrinth.com/mod/moonmoonmoon)**, **[DEEP](https://modrinth.com/mod/deepbta)**, and/or **[Better With Aether](https://modrinth.com/mod/better-with-aether-bta)**, but this mod was cranked out all in a single night, and as of writing this I am hardly awake.

## Multiplayer support?
I haven't tested it yet. It may work, it may not work, I genuinely have no clue.
Unfortunately, I'm not able to reliably test multiplayer if it *is* broken, but it certainly isn't off the table for a future release if that is the case.
