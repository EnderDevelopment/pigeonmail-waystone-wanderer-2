# Aeromail — A Minecraft Mail & Fast Travel Mod

Aeromail is a lightweight Fabric mod for Minecraft that adds a carrier-pigeon style item delivery system and feather-based fast travel to your world. Craft a Pigeon Post to set a home address, address a Feather Parcel to it, and send up to nine stacks of items from anywhere directly to that post — even across dimensions. For personal travel, attune a Waypoint Feather and teleport yourself to the bound location. A compact advancement tree guides new players from their first parcel all the way to defeating the Ender Dragon, giving the mod a gentle mini-adventure arc without changing core gameplay.

## Install

1. Install Fabric Loader 0.20.1 or newer for Minecraft 26.3 (Java 25 required).
2. Download and install Fabric API into your `mods` folder.
3. Place the Aeromail jar into your `mods` folder.
4. Launch the game. The mod logs "Aeromail initialized" on startup.

## Use

**Sending items (Pigeon Post + Feather Parcel):**

1. Craft a Pigeon Post: 4 sticks + 4 feathers around a barrel (shaped recipe).
2. Right-click any block with the Pigeon Post to bind it as your delivery address. The block coordinates are stored on the item and shown as its custom name.
3. Craft a Feather Parcel: paper + feather + lead (shapeless, yields 2).
4. Right-click the Feather Parcel while holding it to send it. It must first be bound to a Pigeon Post (use the parcel on/with a bound post context — an unaddressed parcel will warn you).
5. On use, up to 9 stacks are taken from your inventory (your other Aeromail items are excluded) and delivered to the bound post location, dropped above the target block with a sound. Works across dimensions if the destination dimension is loaded.

**Fast travel (Waypoint Feather):**

1. Craft a Waypoint Feather: feather + ender pearl + gold ingot (shapeless).
2. Attune it to a bound Pigeon Post location.
3. Use it to teleport yourself to that spot. The feather is consumed (one use).

**Advancement journey:**

- Aeromail (root) — craft a Pigeon Post
- Wing and a Prayer — send your first parcel
- Featherweight Traveler — travel with a Waypoint Feather
- The Long Route — carry mail through a stronghold
- First Flight of the Dragon — defeat your first Ender Dragon

**Command:** `/aeromail` prints a quick in-game usage reminder.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/023840e8-c080-499e-817e-037b9cd3b2a8?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=023840e8-c080-499e-817e-037b9cd3b2a8
