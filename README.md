I'm Matolix2024, and this is my Playtime plugin, designed to support nearly every Minecraft version from 1.21.4 up to the latest release. (we use the modern Brigardian command technic)

Lightweight doesn't mean it lacks good features, it simply means it's not bloated. From my experience I can say, a playtime plugin doesn't need the craziest over-engineered features.
It just needs to display players' playtime cleanly and reliably. Plus, it's completely Open-Source, so you can inspect *every* line of code yourself.

At the moment, it only supports PaperMC and its forks.
Just so you know how my plugin gets the Statistics, I use something called PLAY_ONE_MINUTE from Paper's API that gets the data from the World folder. So better not deleting the data or your players 
won't have that much Playtime anymore.
````java
Statistic.PLAY_ONE_MINUTE
````
And using a statistic that every server has is another big optimization because the plugin doesn't need to count playtime itself.

> [!CAUTION]
> By deleting the whole `level-name` world folder, your players will lose their playtime statistic.

The whole plugin to the time of writing this is only ~100 lines of code. And that shows again what a good plugin needs.
But wait what if you want to change the color of the GUI? Actually with my plugin it's the only thing you should not be scared of. I always try to hardcode as little as possible and put nearly everything in the `config.yml` 
that you can edit in the `root/plugins/Playtime/config.yml`.

#### Main Configuration
> [!TIP]
> When updating the plugin to a newer version we/I recommend deleting the `./Playtime/config.yml` to update it.
> You can also stay with the old one if nothing changed. You can see the newest one in this chapter.

<details>
<summary>Click to view the default <code>config.yml</code></summary>

```yaml
# Config of Playtime Plugin by Matolix2024
# Licensed under the MIT license
# Copyright (c) 2026 Matolix2024

# Legacy Color/Chat format is no longer supported in versions after 0.1.3x
# Only MiniMessage format supported
# For more information about MiniMessage format check the Adventure API documentation
gui-settings:
  size: 27
  title: "<green><bold>Playtime"

player-settings:
  displayname: "{rank} <yellow>{player}"
  lore:
    - "<gray>Playtime: <green>{time}"
  playerhead: true

format:
  time-format: "{days}d {hours}h {minutes}m"

messages:
  wrong-command: "<red>Wrong! Usage: /playtime"
```

</details>

#### License
> [!IMPORTANT]
> Licensed under the [MIT License](LICENSE)

