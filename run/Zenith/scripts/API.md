# Zenith JS API v3

Скрипт — папка `scripts/<имя>/main.js` (другие файлы подключаются через `include("utils.js")`)
или одиночный файл `scripts/<имя>.js`. Сохранение файла перезагружает скрипт на лету:
подписки, таймеры, модули и настройки снимаются, значения настроек и бинды переносятся.
Если новая версия не собралась или упала при запуске — продолжает работать прошлая.

Шапка (первые 30 строк): `// @name`, `// @author`, `// @version`, `// @description`, `// @api 3`,
`// @tags a,b`, `// @color #RRGGBB`, `// @link https://...`, `// @net example.com, api.site.org` (домены для http),
`// @permissions chat, ai` (разрешения — обязательны скриптам из маркета, см. ниже).

Управление: `.js list | on <имя> | off <имя> | reload [имя] | new <имя> [empty|hud|esp|combat|chat]
| eval [имя] <код> | log [имя] | test <имя> | clear | api`.

## Версии API
Текущая версия — в `script.api`. Скрипт объявляет нужную версию шапкой `// @api 1`
или вызовом `requireApi(1)`: на старом клиенте загрузка отклоняется с понятной ошибкой,
а не падает посреди работы. Старые имена сохраняются как алиасы; что меняется — ниже, в истории.

### История
- v1 — первая версия: модули, настройки, события, хуки, пакеты в обе стороны, рендер, MCP.
- v2 — звук, картинки и фото, частицы и спрайты, 3D-текст, метки, окна и экраны, тосты, скорборд/таб/боссбары/титры,
  таблички и книги, постройка и ломание блоков, Baritone, камера, погода и время на клиенте, подсветка и скрытие
  сущностей, http по белому списку, облачные каналы между игроками, безопасные пакеты, друзья и конфиги,
  require/exports между скриптами, группы настроек, переводы, профайлер, анимации, ai.ask.
- v3 — разрешения для скриптов из маркета, инвентарь (moveTo, quickMove, sort, equipBest), контейнеры и торговля,
  мир (chunks, heightAt, entitiesIn, nearest), бой (predict, canHit, damageCalc), схематики .nbt и стройка,
  маршруты Baritone (follow, waypoints, onArrive), чат (history, parse, send с очередью), сервер (tps, players, brand, motd),
  события title/actionbar/bossbar/sound_received/item_pickup/block_update/container_open, виджеты интерфейса,
  «остров», свой прицел, следы/сферы/лучи/предметы в мире, эффекты текста, свой скин и плащ, музыка клиента,
  QR-коды, текст в картинку, мап-арт, озвучка и запись микрофона, тесты, debug-панель, profile, script.keep,
  events.every/debounce/throttle.

## Безопасность
- Движок — Rhino (ES6) в режиме интерпретатора. Java недоступна вовсе: нет `Packages`, `java`,
  `getClass`, рефлексии, процессов и нативных библиотек.
- Скрипт видит только API ниже. Все объекты — JS-обёртки; сырые объекты игры и клиента не выдаются.
- 250 мс процессорного времени на один вызов, 3 с на загрузку. Превышение прерывает вызов;
  три превышения за 30 секунд — скрипт останавливается. Скрипт, который пять секунд подряд занимает больше
  350 мс в секунду, тоже останавливается — он тормозит игру.
- Массивы и строки — до миллиона элементов; ArrayBuffer и типизированные массивы недоступны.
- 5 ошибок подряд — скрипт останавливается. Любая ошибка не роняет клиент.
- `storage` — свой JSON до 256 КБ. Файлы — только внутри своей папки (картинки, звуки, lang/*.json).
- Сеть: `http.*` ходит только на домены из шапки `// @net`, без редиректов, без локальной сети,
  30 запросов в минуту, ответ до 2 МБ. Облачные каналы — только пати и взаимные друзья, 120 сообщений в минуту.
- Буфер обмена — только запись (`client.setClipboard`).
- Картинки проверяются до распаковки (до 16384 по стороне и 40 Мпикс исходника, итог до 2048), звук — до 2 минут.
- `@net` принимает только полноценные домены (`api.example.com`), не зоны вроде `com` или `github.io`.

## Разрешения
Скрипт, установленный из маркета, получает только объявленные возможности. Свои скрипты — всё без ограничений.
Шапка: `// @permissions chat, ai, screenshot` — игрок видит список при установке и на карточке.
- `chat` — `client.say`, `client.command`, `chat.send`, `packets.send("chat"|"command")`.
- `ai` — `ai.ask` (ключ игрока; не больше 10 в минуту и 150 в сутки, `ai.usage()`).
- `screenshot` — `image.screenshot`.
- `modules` — управление модулями и настройками клиента через `client.module(...)` (модули других скриптов — никогда).
- `friends` — `client.friends.add/remove`. `configs` — `client.configs.load`. `clipboard` — `client.setClipboard`.
- `microphone` — `sound.record`. `tts` — `sound.tts`.
- Сеть объявляется отдельно — доменами в `// @net`.

## Глобалы
- `Module(name[, {category, description, enabled}])` → модуль в меню клиента.
  Методы: `enabled() toggle() setEnabled(b) key() setKey(code) onEnable(fn) onDisable(fn)` и фабрики настроек.
  Категории: combat, movement, render, player, misc.
- Фабрики настроек (у модуля и у глобального `settings`): `checkbox(name, def)`, `slider(name, def, min, max, step[, unit])`,
  `mode(name, [варианты], def)`, `multi(name, [варианты], [включённые])`, `color(name, 0xAARRGGBB)`,
  `text(name, def)`, `bind(name, keyCode)`, `button(name, fn)`.
  Хэндл: `get() set(v) toggle() is(s) enabled(s) isKey(code) options() visibleIf(fn) name type`.
  Значение восстанавливается сразу при создании — его можно читать на верхнем уровне.
- `events.<имя>(fn[, priority])`, `events.on(name, fn[, priority])`, `events.once`, `events.off(id)`, `events.names()`.
  Приоритет: highest, high, normal, low, lowest. Отмена: `e.cancel()` или `return true`.
- `player` — свой игрок: позиция, здоровье, еда, эффекты, `mainHand()`, `lookingAt()`, `slot(n)`,
  `attack(entity)`, `interact(entity)`, `useItem()`, `stopUsing()`, `swing()`, `jump()`, `setSprinting(b)`,
  `setVelocity(x,y,z)`, `addVelocity`, `setLook(yaw, pitch)`, `inventory`.
- `player.inventory` — `slot(i) size() hotbar() find(id) findBlock() count(id) toHotbar(i[, slot]) swap(i, hotbar) drop(i, whole)
  screenSlot(i) click(screenSlot, button, action) close() containerOpen() containerTitle() containerSlots()`.
- `world` — `exists time day dimension raining thundering players() entities([livingOnly, radius])
  entity(id) block(x,y,z) blockAt(x,y,z) blockId(x,y,z) findBlocks(id, radius≤24, limit) raycast(yaw, pitch, range, fluids)
  raycastBetween(x1,y1,z1,x2,y2,z2)`.
- Сущность: `id name type x y z pos renderPos prevPos velocity yaw pitch eyeY width height box alive isPlayer
  isLiving isSelf isFriend onGround sneaking sprinting invisible distance distanceTo canSee health maxHealth
  absorption armor hurtTime gliding usingItem blocking mainHand offHand armorItems effects ping` (методы).
- Предмет (снимок, поля): `empty id count name maxCount damage maxDamage durability food block lore enchants
  cooldown`, методы `is(id) enchant(id)`.
- Блок (снимок, поля): `id x y z air liquid solid replaceable full hardness luminance properties`, `is(id)`.
- `input` — `press(name, ticks) hold(name, ticks) release(name) isDown(name) keyDown(code) mouseDown(button)`;
  имена: forward back left right jump sneak sprint attack use drop swap inventory pick.
- `rotation` — `set(yaw, pitch, {speed, pitchSpeed, priority, ticks}) lookAt(x, y, z, opts) angleTo(x,y,z)
  server() camera()`. Зови каждый тик, пока нужен поворот.
- `render` (только в render2d) — `text(t, x, y, color, size, font) textCenter textRight textWidth textHeight
  rect(x,y,w,h,color,radius) outline(x,y,w,h,thickness,color,radius) circle(cx,cy,r,color)
  arc(cx,cy,r,degrees,thickness,color) blur(x,y,w,h,radius,strength,tint) item(id,x,y,size,count)
  clip(x,y,w,h,fn) width() height() toScreen(x,y,z)`. Шрифты: medium, bold, semibold, regular.
- `render3d` (только в render3d) — `box(x1,y1,z1,x2,y2,z2, fill, outline, width, depth)
  blockBox(x,y,z, ...) entityBox(entity, ...) line(x1,y1,z1,x2,y2,z2, color, width, depth)`.
- `Color` — `rgb(r,g,b[,a]) hex("#RRGGBB") alpha(c, 0..1) mix(c1,c2,t) hsb(h,s,b[,a]) rainbow(speed, offset)
  accent() red green blue alphaOf`. Цвета — числа 0xAARRGGBB, пиши все 8 цифр.
- `client` — `msg info success warn error say command username server fps ping inGame screen screenOpen
  width height isFriend setClipboard modules() module(name)`. Хэндл модуля клиента:
  `enabled toggle setEnabled key settings() setting(name)`.
- `mc` — `fps paused width height windowWidth windowHeight fov sensitivity renderDistance time`.
- `storage` — `get(key, def) set(key, value) remove(key) keys() size()`.
- `commands.register(name, fn(argsString, argsArray))` — своя команда `.name`.
- `keys.code("r")`, `keys.name(code)`.
- `setTimeout setInterval clearTimeout clearInterval Timer() print console.log/info/warn/error chat include script`.
- Настройки группами: `var g = settings.group("Цвета"[, открыта])` (и `mod.group(...)`) → у `g` те же фабрики,
  настройки скрываются вместе со сворачиванием группы; `g.toggle`, `g.open()`.
- `script` — `id name version author api stats() resetStats() checkUpdate(fn) update() keep(name, initial) forget(name) settingsUI()`.
  `stats()` → `{totalMs, calls, avgMs, peakMs, msPerSecond}` — профайлер скрипта.
  `script.keep("state", {count: 0})` — объект, который переживает перезагрузку скрипта (сохраняется при выгрузке).

## Частые ошибки
- Сущности и `player` отдают значения методами: `player.x()`, `e.health()`. Предметы, блоки и эффекты — снимки с полями:
  `item.count`, `item.block`, `block.air`, `block.id`.
- `world.block(x,y,z)` и `world.blockAt(x,y,z)` → объект блока; `world.blockId(x,y,z)` → строка id.
- `player.place(x,y,z)` ставит блок в точку только при опоре рядом; строй снизу вверх, по блоку за тик, проверяй результат.
- `player.inventory.findBlock()` → индекс первого блока, `toHotbar(i[, slot])` → взять его в руку. Индексы инвентаря: 0-8 хотбар,
  9-35 рюкзак, 36-39 броня, 40 левая рука; `swap(i, hotbar)` и `drop(i)` принимают эти же индексы.
- Одна функция — не дольше 250 мс: долгие действия растягивай по тикам (`events.every`, `schematic.build`).
- Скрипт из маркета без `// @permissions` не может писать в чат, звать нейросеть и т.д. — объяви, что нужно.

## Звук
- `sound.play(id[, volume, pitch])` → хэндл (`stop() playing()`) — ванильный звук (`"entity.player.levelup"`, `"block.note_block.pling"`)
  или свой файл из папки скрипта (`"sounds/fart.ogg"`, `.ogg`/`.wav`, до 8 МБ).
- `sound.play3d(id, x, y, z[, volume, pitch])` — звук в точке мира (свои файлы — с затуханием и стерео).
- `sound.loop(file[, volume, pitch])` — зацикленный свой звук. Свои звуки возвращают хэндл:
  `stop() playing() volume(v) pitch() progress() duration() move(x,y,z) range(blocks)`.
- `sound.load(file)` → `{duration, channels, rate}`, `sound.stopAll()`, `sound.ids(filter)`, `sound.files()`.
- Хук `sound` — любой игровой звук перед проигрыванием: `e.id e.category e.x e.y e.z`, `e.cancel()`.

## Картинки и фото
- `image.load("images/cat.png")` (png, jpg, gif с анимацией, bmp; до 2048×2048), `image.create(w, h[, color])`,
  `image.list()`, `image.pick(fn(img))` — игрок выбирает фото на ПК, оно копируется в `images/` скрипта,
  `image.screenshot(fn(img)[, downscale])` — снимок экрана, `image.fromUrl(url, fn(img, err))` — по белому списку `@net`.
- Картинка: `width() height() frames() animated() get(x,y) set(x,y,c) fill(c) rect(x,y,w,h,c) circle(cx,cy,r,c)
  line(x1,y1,x2,y2,c) draw(img, x,y[,w,h]) filter(name[, amount]) crop(x,y,w,h) resize(w,h) rotate(90|180|270)
  flip([horizontal]) copy() average() save("name.png") release()`.
  Фильтры: grayscale, invert, sepia, brightness, contrast, threshold, opacity, blur, pixelate.
- Отрисовка: `render.image(img, x, y[, w, h, {radius, color, rotation, u1, v1, u2, v2}])`,
  `render.head(playerOrName, x, y, size[, radius])` — голова со скина, `render.gradient(x,y,w,h,c1,c2[, vertical])`,
  `render.mouse()` → `{x, y, left, right}`.

## Частицы, 3D-текст, метки
- `particles.spawn(type, x,y,z[, vx,vy,vz, count, spread])` — ванильные (`particles.ids()`).
- `particles.image(img, x,y,z, {vx,vy,vz, gravity, drag, size, spin, life, fade, color})` — спрайт-частица из картинки,
  `particles.text(text, x,y,z, {...})` — летающий текст (урон, эмодзи), `particles.burst(imgOrText, x,y,z, count, speed[, opts])`
  — взрыв во все стороны, `particles.clear()`, `particles.count()`.
- `render3d.text(text, x,y,z[, {scale, color, background}])`, `render3d.circle(x,y,z, r, color[, width, segments])`,
  `render3d.path([[x,y,z], ...], color[, width])`.
- `waypoints.add(name, x,y,z[, color, beam])`, `remove(name)`, `clear()`, `list()` — метки с дистанцией и лучом.

## Интерфейс
- `ui.toast(title[, text, ms])` — уведомление клиента.
- `ui.window(name, {title, width, height, x, y}, render(w, h, mx, my)[, click(x, y, button)])` — своё окно на HUD,
  двигается мышью в открытом чате, позиция сохраняется. `ui.hud(...)` — то же без рамки.
  Хэндл: `show hide toggle visible resize move setTitle x y close`.
- `ui.screen({title, render(w, h, mx, my), click(x,y,button), release, scroll(delta,x,y), key(code, mods), char(c), close(), pause, blur})`
  — свой полноэкранный экран, `ui.close()`, `ui.isOpen()`, `ui.button(label, x,y,w,h, mx,my)` → hovered.

## Мир и игрок (дополнительно)
- `world.scoreboard()` → `{title, lines[{text, owner, score}]}`, `world.tablist()` → `{header, footer, players[{name, display, ping, gamemode}]}`,
  `world.bossbars()`, `world.title()` → `{title, subtitle}`, `world.sign(x,y,z)` → `{front[], back[]}`,
  `world.biome(x,y,z)`, `world.light(x,y,z[, "block"|"sky"])`.
- `world.glow(entity, color|false)` — подсветка сквозь стены своим цветом, `world.hide(entity[, bool])` — скрыть сущность.
- Предмет: `item.details()` → `{pages, title, author, components}` (книги и компоненты).
- `player.place(x,y,z[, side, hand])` → true/false — ставит блок из руки В точку (x,y,z). Нужна опора: соседний твёрдый блок
  (земля снизу или стена сбоку) — в воздух блок не встаёт, строй снизу вверх. До цели не дальше ~5 блоков.
  `player.useOn(x,y,z[, side])` — ПКМ по самому блоку (кнопки, двери, сундуки), `player.breakBlock(x,y,z[, side])` (звать каждый тик),
  `player.stopBreaking()`, `player.selectSlot(i)`, `player.item()`.
- `pathfind.goto(x, y, z)` / `goto(x, z)` / `near(x,y,z,range)` / `mine(["diamond_ore"])` / `stop()` / `active()` — Baritone.
- `camera.perspective(["first"|"back"|"front"])`, `camera.zoom(factor)`, `camera.freecam([bool])`, `camera.position() yaw() pitch()`.
- Хуки `hurt_cam`, `view_bob`, `brightness`, `world_time`, `rain`, `thunder` — визуально, только у тебя.

## Сеть и облако
- `http.get(url[, {headers}], fn(res, err))`, `http.post(url, body|object[, {headers}], fn)`, `put`, `delete`,
  `http.webhook(url, text[, username])` — Discord-вебхук. Ответ: `status ok body headers json()`.
  Домен обязан быть в шапке: `// @net discord.com, api.example.com`.
- `cloud.send(channel, data[, "party"|"friends"|uid])`, `cloud.on(channel, fn(data, from))`, `cloud.online()`, `cloud.me()`
  — обмен данными между игроками с этим же скриптом (пати-метки, синхронизация таргета, мини-игры).
- `packets.send(name, ...)` — безопасные пакеты: swing, slot, sprint, look, ground, swap_hands, drop, release_use, close, chat, command.
- `client.friends.list/is/add/remove`, `client.configs.list/load`.

## Между скриптами и прочее
- `exports.foo = ...` — поделиться функциями; `require("id-скрипта")` — получить `exports` другого включённого скрипта.
- `i18n.t(key[, vars])`, `i18n.lang()` — переводы из `lang/ru.json`, `lang/en.json` в папке скрипта.
- `anim.to(key, target, ms[, easing])` — плавное значение, `anim.ease(name, t)`, `anim.pulse(ms)`;
  изинги: linear, in, out, inOut, cubicIn, cubicOut, expoOut, backOut, elastic, bounce.
- `util.lerp clamp random randomInt pick now format time distance uuid base64 unbase64`.
- `ai.ready()`, `ai.ask(prompt, fn(text, err)[, {system}])` — вопрос нейросети игрока (ключ из вкладки AI),
  до 10 в минуту и 150 в сутки; `ai.usage()` → `{today, limit}`. Скрипту из маркета нужно `// @permissions ai`.
- `require("id")` отдаёт копию данных `exports` и функции-посредники: вызов выполняется внутри скрипта-владельца,
  аргументы и результат передаются копией (JSON), функции-колбэки не передаются.

## Инвентарь, контейнеры, торговля
- `player.inventory.moveTo(from, to)`, `quickMove(i)` (shift-клик), `sort()` — рюкзак по id,
  `equipBest("sword"|"axe"|"pickaxe"|"shovel"|"hoe"|"armor")` — лучшее по материалу и чарам.
- `containers.open(x, y, z, fn(items, err)[, ticks])` — ПКМ по блоку и ждать окно; `isOpen() title() items()`
  (`slot` у каждого предмета), `take(slot)`, `takeAll([id])`, `put(playerIndex)`, `close()`.
- Жители: `containers.trades()` → `[{index, buy, buy2, sell, uses, maxUses, disabled}]`, `selectTrade(i)`, `buyTrade(i)`.

## Мир, бой, стройка, маршруты
- `world.chunks([radius])` → загруженные чанки `[{x, z}]`, `world.isLoaded(x, z)`, `world.heightAt(x, z)`,
  `world.entitiesIn(x1,y1,z1,x2,y2,z2[, livingOnly])`, `world.nearest(type[, radius])` —
  type: player, hostile, animal, item, living или id (`zombie`).
- `combat.predict(entity, ticks)` → позиция через N тиков, `combat.canHit(entity[, range])`,
  `combat.armorValue(entity)` → `{armor, toughness}`, `combat.attackDamage()`,
  `combat.damageCalc(entity[, damage])` → `{raw, afterArmor, kills, hits}`.
- `player.elytra.boost()` — фейерверк из хотбара или левой руки, `elytra.equipped() durability() gliding()`,
  `player.nearbyBlocks(radius≤8[, id|[ids]])` → блоки рядом.
- `schematic.load("house.nbt")` (структуры Minecraft) → `{size, blocks[{x,y,z,id}], count}`, `schematic.fromList([...])`,
  `schematic.build(схема, x, y, z, {perTick, delay, onProgress(done, total), onDone(missing)})` →
  `{pause resume stop done progress()}` — ставит блоки из инвентаря снизу вверх. `schematic.stopAll()`.
- `pathfind.follow(entity)`, `pathfind.waypoints([[x,y,z], [x,z], ...][, {loop}])`, `pathfind.onArrive(fn(index, reached))`,
  `pathfind.route()`.

## Чат и сервер
- `chat(text)` — локальное сообщение (как раньше). `chat.history([n])` → `[{time, text}]`,
  `chat.parse(text)` → `{kind: public|private|system, rank, name, message, raw}`,
  `chat.send(text[, {delay}])` — очередь с паузой (по умолчанию 1.2 с), `chat.queue()`, `chat.clearQueue()`.
- `server.tps()`, `server.lagging()`, `server.players()` → `[{name, ping, gamemode}]`, `server.online()`,
  `server.brand()`, `server.address()`, `server.name()`, `server.motd()`, `server.version()`, `server.singleplayer()`.

## Виджеты и визуал
Виджеты рисуются в `render2d`, окнах `ui.window` и экранах `ui.screen`; состояние хранится по ключу.
- `ui.checkbox(key, label, x, y[, initial])` → bool, `ui.slider(key, x, y, w, min, max[, initial, step])` → число,
  `ui.input(key, x, y, w[, placeholder, initial])` → текст (ввод работает в `ui.screen`), `ui.submitted(key)`,
  `ui.tabs(key, names, x, y, w[, h])` → индекс, `ui.list(key, items, x, y, w, rowH[, maxRows])` → выбранный индекс,
  `ui.scrollList(key, delta)`, `ui.graph(values, x, y, w, h[, color, {min, max, fill}])`, `ui.progress(x, y, w, h, t[, color])`,
  `ui.value(key)`, `ui.setValue(key, v)`.
- `ui.island(title[, text, ms, {color, icon}])` — уведомление-остров сверху по центру.
- `crosshair.set(img|fn(cx, cy)[, size])`, `crosshair.hide()`, `crosshair.reset()` — свой прицел.
- `render.glow(x, y, w, h, color[, radius, spread])`, `render.glowText(text, x, y, color, size, font[, glowColor, radius])`,
  `render.outlineText(text, x, y, color, outlineColor, size, font)`, `render.chromaText(text, x, y, size, font[, speed, spread])`.
- `render3d.trail(entity[, ms, color, width])` — след за сущностью, `render3d.clearTrails()`,
  `render3d.sphere(x, y, z, r[, color, segments, width])`, `render3d.beam(x, y, z[, height, color, width])`,
  `render3d.item(id, x, y, z[, size])` — иконка предмета в мире.
- `player.skin(img[, slim])` / `player.skin(null)`, `player.cape(img)` / `player.cape(null)` — видно только тебе.

## Музыка и медиа (дополнительно)
- `music.current()` → `{title, artist, playing, position, duration}` или null, `music.playing()`,
  `music.toggle() next() previous() seek(sec)` — плеер, который показывает клиент.
- `image.qr(text[, {scale, margin, color, background}])`, `image.text(text[, {size, color, background, padding, bold, font}])`,
  `image.mapArt(img)` → 128×128 в палитре карт.
- `sound.tts(text[, {rate, volume, onDone}])` — озвучка (Windows), `sound.speaking()`;
  `sound.record(ms≤30000, fn(file, err))` — запись микрофона в `sounds/rec-*.wav`, `sound.recording()`.

## Разработка
- `test(name, fn)` + `assert(cond[, msg])`, `assert.eq(a, b)`, `assert.near(a, b[, eps])`, `assert.throws(fn)`;
  запуск — `.js test <имя>`.
- `debug.watch(name, value)`, `debug.unwatch(name)`, `debug.panel(true)` — панель значений и нагрузки на экране;
  `debug.line(x1,y1,z1,x2,y2,z2[, color, ms])`, `debug.box(x, y, z[, color, ms])`, `debug.point(...)`, `debug.text(text, x, y, z[, color, ms])`, `debug.clear()`.
- `profile.mark(name)` / `profile.end(name)`, `profile.measure(name, fn)`, `profile.report()`, `profile.reset()`.
- `events.every(ticks, fn)`, `events.debounce(ms, fn)` → функция, `events.throttle(ms, fn)` → функция.

## Хуки
Хуки меняют поведение игры и клиента в точках, где раньше миксины звали модули напрямую.
`hooks.on(name, fn(e)[, "early"|"late"])`: early — до модулей клиента, late (по умолчанию) — после.
Вернуть true у хуков с отменой — то же, что `e.cancel()`.
- `entity_reach` — дистанция удара по сущностям: e.value, e.vanilla; e.set(v)
- `block_reach` — дистанция взаимодействия с блоками: e.value, e.vanilla; e.set(v)
- `firework_boost` — разгон фейерверком на элитрах: e.velocity, e.player, e.look, e.life; e.set(x, y, z)
- `text` — любой текст игры перед отрисовкой: e.text; e.setText(s), e.replace(a, b) — очень частый хук
- `fire_overlay` — оверлей огня на экране: e.cancel()
- `wall_overlay` — оверлей блока в голове: e.cancel()
- `darkness` — затемнение от эффекта Darkness 0..1: e.value; e.set(v)
- `nausea` — сила эффекта тошноты 0..1 — качание экрана и зелёная накладка: e.value; e.set(v)
- `effect_fog` — туман от эффекта: e.kind (blindness или darkness); e.cancel()
- `hurt_cam` — тряска камеры при уроне: e.cancel()
- `view_bob` — покачивание камеры при ходьбе: e.cancel()
- `brightness` — яркость (gamma) 0..1+, e.value; e.set(v) — например 10 для полной яркости
- `world_time` — время суток мира на клиенте в тиках (0..24000): e.value; e.set(t) — только визуально
- `rain` — сила дождя на клиенте 0..1: e.value; e.set(v) — только визуально
- `thunder` — сила грозы на клиенте 0..1: e.value; e.set(v) — только визуально
- `sound` — игровой звук перед проигрыванием: e.id, e.category, e.x, e.y, e.z, e.volume, e.pitch; e.cancel()

## События
- `tick` — каждый тик клиента (20/с), и в меню
- `update` — тик своего игрока, до физики
- `render2d` — каждый кадр поверх HUD: рисуй render.* ; e.partial
- `render3d` — каждый кадр мира: рисуй render3d.* ; e.partial
- `key` — клавиша: key, action, mods, press, release, repeat, screenOpen
- `mouse` *(отменяемое)* — кнопка мыши: button, press, release, screenOpen
- `scroll` *(отменяемое)* — прокрутка колеса в игре: vertical, horizontal
- `look` *(отменяемое)* — поворот мышью за кадр: dx, dy; setDx(v), setDy(v)
- `attack` *(отменяемое)* — удар по сущности: target, stage ('pre'/'post')
- `move` *(отменяемое)* — вектор движения тика: x, y, z; set(x, y, z)
- `move_input` *(отменяемое)* — ввод движения: forward, back, left, right, jump, sneak, sprint; setForward(b)... set(forward, strafe), none()
- `jump` — игрок прыгает
- `sprint` *(отменяемое)* — можно ли бежать: canSprint; setCanSprint(b)
- `fov` *(отменяемое)* — поле зрения: fov; setFov(n)
- `click_slot` *(отменяемое)* — клик по слоту: windowId, slot, button, action
- `break_block` *(отменяемое)* — ломание блока: x, y, z, side
- `chat` *(отменяемое)* — входящее сообщение чата: text; setText(s) — подменить
- `chat_send` *(отменяемое)* — своё сообщение перед отправкой: text, command
- `packet` *(отменяемое)* — пакет: name, send, receive, data(); отмена работает в обе стороны
- `respawn` — возрождение или смена измерения
- `entity_spawn` — сущность появилась: entity
- `entity_death` — сущность умерла: entity
- `module_toggle` — модуль переключён: name, enabled
- `set_screen` — открывается экран: screen (имя класса или '')
- `enable` — скрипт запущен
- `disable` — скрипт остановлен или перезагружается
- `world_change` — сменился мир (вход, измерение)
- `health_change` — здоровье изменилось: e.from, e.to
- `death` — свой игрок умер
- `title` — титр на экране: e.kind (title/subtitle), e.text
- `actionbar` — надпись над хотбаром: e.text
- `bossbar` — изменились боссбары: e.bars[{name, percent, color}]
- `sound_received` — сервер проиграл звук: e.id, e.category, e.x, e.y, e.z, e.volume, e.pitch
- `item_pickup` — ты подобрал предмет: e — предмет, e.picked — сколько
- `block_update` — блок изменился: e.x, e.y, e.z, e.id, e.previous
- `container_open` — сервер открыл контейнер: e.type, e.title, e.syncId
- `server_join` — вход на сервер: e.address
- `server_leave` — выход с сервера
- `screen` — сменился экран: e.screen, e.previous
