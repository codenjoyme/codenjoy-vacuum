<meta charset="UTF-8">

## Symbol breakdown
| Sprite | Code | Description |
| -------- | -------- | -------- |
|<img src="/codenjoy-contest/resources/vacuum/sprite/none.png" style="height:100%;" /> | `NONE(' ')` | Чистая клетка локации. Проезд облагается штрафом. Эффективный пылесос должен меньше гулять по чистым местам и больше убираться. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/vacuum.png" style="height:100%;" /> | `VACUUM('O')` | Сам робот-пылесос. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/start.png" style="height:100%;" /> | `START('S')` | Стартовая точка робота-пылесоса на уровне. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/barrier.png" style="height:100%;" /> | `BARRIER('#')` | Барьер, через который нельзя проехать. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/dust.png" style="height:100%;" /> | `DUST('*')` | Грязь/пыль, которую нужно очистить для того, чтобы пройти уровень. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/switch_left.png" style="height:100%;" /> | `SWITCH_LEFT('←')` | Переключатель движения влево. Заехать можно с любой стороны. Автоматически поворачивает робота в сторону, в которую указывает. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/switch_right.png" style="height:100%;" /> | `SWITCH_RIGHT('→')` | Переключатель движения вправо. Заехать можно с любой стороны. Автоматически поворачивает робота в сторону, в которую указывает. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/switch_up.png" style="height:100%;" /> | `SWITCH_UP('↑')` | Переключатель движения вверх. Заехать можно с любой стороны. Автоматически поворачивает робота в сторону, в которую указывает. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/switch_down.png" style="height:100%;" /> | `SWITCH_DOWN('↓')` | Переключатель движения вниз. Заехать можно с любой стороны. Автоматически поворачивает робота в сторону, в которую указывает. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/limiter_left.png" style="height:100%;" /> | `LIMITER_LEFT('╡')` | Ограничитель въезда. Заехать можно только слева. Выезжать с ограничителя можно в любом направлении. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/limiter_right.png" style="height:100%;" /> | `LIMITER_RIGHT('╞')` | Ограничитель въезда. Заехать можно только справа. Выезжать с ограничителя можно в любом направлении. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/limiter_up.png" style="height:100%;" /> | `LIMITER_UP('╨')` | Ограничитель въезда. Заехать можно только сверху. Выезжать с ограничителя можно в любом направлении. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/limiter_down.png" style="height:100%;" /> | `LIMITER_DOWN('╥')` | Ограничитель въезда. Заехать можно только снизу. Выезжать с ограничителя можно в любом направлении. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/limiter_vertical.png" style="height:100%;" /> | `LIMITER_VERTICAL('║')` | Ограничитель въезда. Заехать можно как сверху, так и снизу. Выезжать с ограничителя можно в любом направлении. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/limiter_horizontal.png" style="height:100%;" /> | `LIMITER_HORIZONTAL('═')` | Ограничитель въезда. Заехать можно как слева, так и справа. Выезжать с ограничителя можно в любом направлении. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/roundabout_left_up.png" style="height:100%;" /> | `ROUNDABOUT_LEFT_UP('┘')` | Карусель. Работает одновременно и как переключатель движения и как ограничитель въезда. Заехать можно слева или сверху, повернет робота наверх или налево соответственно. После проезда карусель поворачиваются по часовой стрелке. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/roundabout_up_right.png" style="height:100%;" /> | `ROUNDABOUT_UP_RIGHT('└')` | Карусель. Работает одновременно и как переключатель движения и как ограничитель въезда. Заехать можно сверху или справа, повернет робота направо или наверх соответственно. После проезда карусель поворачиваются по часовой стрелке. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/roundabout_right_down.png" style="height:100%;" /> | `ROUNDABOUT_RIGHT_DOWN('┌')` | Карусель. Работает одновременно и как переключатель движения и как ограничитель въезда. Заехать можно справа или снизу, повернет робота вниз или направо соответственно. После проезда карусель поворачиваются по часовой стрелке. | 
|<img src="/codenjoy-contest/resources/vacuum/sprite/roundabout_down_left.png" style="height:100%;" /> | `ROUNDABOUT_DOWN_LEFT('┐')` | Карусель. Работает одновременно и как переключатель движения и как ограничитель въезда. Заехать можно снизу или слева, повернет робота налево или вниз соответственно. После проезда карусель поворачиваются по часовой стрелке. | 
