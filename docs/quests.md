# Квесты Echoes

Квесты лежат в `src/main/resources/data/echoes/quests/<имя>.json`, id квеста = `echoes:<имя>`.
Правятся без изменения кода. В игре после правки файлов достаточно `/reload`.

**Прогресс общий на весь мир.** Если один игрок выполнил цель, она засчитана всем.
Награду за выполненный квест получает каждый игрок, который заходил в этот мир
(если был офлайн, получит при следующем входе).

## Формат

```json
{
  "title": "Пропавшая свинья",
  "description": "Текст, который увидят игроки при старте квеста",
  "type": "main",
  "auto": false,
  "requires": ["echoes:другой_квест"],
  "objectives": [
    { "type": "interact", "entity": "minecraft:pig", "text": "Найди свинью" }
  ],
  "rewards": {
    "xp": 30,
    "items": [ { "id": "minecraft:bread", "count": 5 } ]
  }
}
```

- `type`: `main` (сюжет) или `side` (побочка). По умолчанию `side`.
- `auto`: `true` значит квест стартует сам, как только выполнены все `requires` (и при входе игрока).
  Обычно `false`: квест запускает NPC, команда или код.
- `requires`: список квестов, которые должны быть выполнены до старта.

## Типы целей

| type | Что нужно | Поля |
|---|---|---|
| `kill` | убить существ (убийства всех игроков суммируются) | `entity`, `count` |
| `interact` | ПКМ по существу, например «найти свинью» | `entity` |
| `reach` | любой игрок подошёл к точке | `pos` [x,y,z], `radius` (по умолчанию 8), `dimension` (по умолчанию `minecraft:overworld`) |
| `flag` | засчитывается вручную: диалог NPC, команда или код | `key` |

У каждой цели можно задать `text`: так её увидят игроки.
Босс-квест не требует отдельного кода: `kill` с `entity` босса (`echoes:corrupted_echo`,
`echoes:ashen_architect`) засчитается сам, когда кто-то из игроков убьёт босса.

## Команды (нужны права оператора)

```
/echoquest list
/echoquest start <id>
/echoquest complete <id>
/echoquest flag <id> <key>
/echoquest reset <id>
/echoquest reset_all
```

## Для кода (NPC, диалоги)

```java
QuestManager.start(server, QuestRegistry.get(id), false); // запустить, проверяя requires
QuestManager.flag(server, questId, "key");                // отметить цель-флаг
```

## Пока не сделано

Журнал (клавиша J) и трекер на экране, цель «принести предмет».
Сейчас все сообщения идут в чат и над хотбаром, тексты написаны прямо в JSON и коде на русском.
NPC и диалоги описаны в `docs/dialogues.md`.
