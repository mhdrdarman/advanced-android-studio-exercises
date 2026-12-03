# 04 — Whac-A-Mole Game (Multi-Screen)

A simple mole-and-hole game based on *Advanced Android Studio 2023 with Java* by Dr. Ahmad Rahimi.

## Book reference

- Printed pages: 215–223
- PDF pages: 211–219
- Original exercise: پروژه عملی: ساخت بازی موش و چاله (مالتی اسکرین)

## Game design

- Nine holes arranged in a 3 × 3 grid using RelativeLayout.
- A mole ImageView moves to a randomly selected hole every 1,000 milliseconds.
- Tapping the mole adds a point; tapping the background subtracts a point, with a minimum score of zero.
- At ten points, the timer stops and the Start button is enabled again.
- Image dimensions are calculated using DisplayMetrics and the screen width.

## Source files

| File | Purpose |
| --- | --- |
| [MainActivity.java](MainActivity.java) | Screen sizing, random movement, timer and scoring |
| [activity_main.xml](activity_main.xml) | Game board, score display and Start button |

## Required resources

The layout references three drawable resources: `land`, `hole` and `mole`. The original standalone image files were not provided with the scanned book. They are not included here; supply authorized images with those names in `res/drawable/` if running the exercise.

## Textbook transcription notes

The printed example uses inconsistent Java variable names between the declarations on page 219 and the code on pages 220–221. The original identifiers have deliberately been retained, as requested, rather than silently corrected. The following pairs refer to the same intended objects:

| Declared | Used later |
| --- | --- |
| Relative_mole_mesh | Relative_1 |
| BTN_mole_mesh_start | Btn_Start |
| IMG_mole_mesh | Img_Mole |
| TV_mole_mesh_score | Tv_Score |
| pos_rnd_mole_mesh | random_Hole |
| Timer_Play_Game_Mole_Mesh | Timer_Play |
| score_mole_mesh | score |

The Java excerpt references `R.id.Relative1`, while the printed XML declares `Relative_mole_mesh`. These identifiers need to be reconciled before compiling. The original TimerTask also updates view coordinates directly from a background thread; this is preserved for fidelity, not recommended as a production pattern.

The Java package, imports and enclosing activity class were supplied as scaffolding. Source only; no build or runtime tests have been performed. See [NOTICE.md](../../NOTICE.md) for attribution and rights information.
