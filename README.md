
# Tengu's AutoClicker

A lightweight Java desktop autoclicker with configurable clicking, coordinate selection and global keyboard shortcuts.

## Features

- Adjustable click interval (milliseconds)
- Optional random interval offset
- Left, right and middle mouse clicks
- Double-click support
- Fixed screen coordinate clicking
- Coordinate selection using mouse clicks
- Configurable global keyboard shortcuts
- Simple graphical user interface
- Shortcut settings saved between sessions

## Default Shortcuts

| Shortcut | Action |
|---|---|
| F6 | Start / Pause |
| F8 | Stop |
| F9 | Select Position |

## Download

Download the latest Linux AppImage from the [Releases](../../releases) page.

### Running the AppImage

Make the file executable:

```bash
chmod +x Tengu's_AutoClicker-x86_64.AppImage
```

Run it:

```bash
./Tengu's_AutoClicker-x86_64.AppImage
```

## Compatibility

- Linux x86_64
- X11 recommended for global keyboard shortcuts and coordinate selection
- Wayland support may be limited due to native input handling

## Built With

- Java 25
- Swing (GUI)
- JNativeHook (global input detection)

## License

Currently not specified.
