<meta charset="UTF-8">

## Intro

The game server is available for familiarization reasons
[http://codenjoy.com/codenjoy-contest](http://codenjoy.com/codenjoy-contest).

This is the open source game. To realize your game, correct errors in the current
version and make the other corrections, you should
[fork the project](https://github.com/codenjoyme/codenjoy) at first.
There is the description in the Readme.md file in the repository root.
It is specified in the description what to do next.

If any questions, please write in [skype:alexander.baglay](skype:alexander.baglay)
or Email [apofig@gmail.com](mailto:apofig@gmail.com).

Game project (for writing your bot) can be
found [here](https://github.com/codenjoyme/codenjoy-clients.git)

## What is the game about

Keep in mind: when writing your bot you should stick to its movement logic.
The rest of the game is ready for you.

You need to write a program for a robot vacuum cleaner,
the task of which is The goal is to clean the entire
location from dust.

The robot vacuum cleaner does not know how to turn on
the move and moves in the selected direction until it stops.
After the robot vacuum cleaner has stopped, it can
decide to move in some available direction

One player on the field. You can only win when the location is
completely cleared. You can only lose driving yourself into
a dead end. In this case, you need to ask to restart (see below)
the level.

Players compete each in their own location for the title of
the fastest and smartest a cleaning robot, after all
points are awarded for collecting dust and are removed
for driving through already cleared cells.

## Connect to the server

So, the player [registers on the server](../../../register?gameName=vacuum)
and joining the game.

Then you should connect from client code to the server via websockets.
This [collection of clients](https://github.com/codenjoyme/codenjoy-clients.git)
for different programming languages will help you. How to start a
client please check at the root of the project in the README.md file.

If you can't find your programming language, you're gonna
have to write your client (and then send us to the mail:
[apofig@gmail.com](mailto:apofig@gmail.com))

Address to connect the game on the server looks like this (you can
copy it from your game room):

`https://[server]/codenjoy-contest/board/player/[user]?code=[code]`

Here `[server]` - domain/id of server, `[user]` is your player id
and `[code]` is your security token. Make sure you keep the code
safe from prying eyes. Any participant, knowing your code, can
play on your behalf.

In the client code, you need to find a similar line and replace it
with your URL - thereby, you set the login / password to access the
server. Then start your client and make sure the server receives
your client's commands. After that, you can start working on the
logic of the bot.

## Message format

After connecting, the client will regularly (every second)
receive a string characters — with the encoded state of
the field. The format is as follows:

`^board=(.*)$`

You can use this regular expression to extract a board from
the resulting string. 

## Field example

Here is an example of a string from the server.

<pre>Board=###########*O#┌**#*##*##*#*#*##****#*#*#######***##*O******##╥#*###**##*#*###**##**←###**###########</pre>

The length of the string is equal to the area of the field.
If you insert a hyphen character strings every
`sqrt(length(string))` characters, then you will get a readable
field image.

<pre>##########
#*O#┌**#*#
#*##*#*#*#
#****#*#*#
######***#
#*O******#
#╥#*###**#
#*#*###**#
#**←###**#
##########</pre>

The first character of the line corresponds to the cell located
in the upper left corner and has the coordinate `[9, 0]`.
The first character of the last line is at the origin `[0, 0]`.
In this example, the position of the robot vacuum cleaner
(symbol `O`) is `[8, 1]`.

## Symbol breakdown

Please [check it here](elements.md).

`SWITCH_*` - The direction indicators. They can be entered from any direction,
but the robot will automatically change the direction of
movement according to the pointer. Directions to the index
it is not subject to a fine. The pointer can't be dusty.

`LIMITER_*` - Traffic limiters that can only be entered from a certain
direction (on the left, right, top, bottom, left and right,
bottom and top, respectively.) Driving on the limiters is
not subject to a fine. The limiter cannot be dusted.

`ROUNDABOUT_*_*` - "Carousels" - platforms that work both as limiters and as signposts
when passing through through the carousel, she turns in a clockwise
direction. You can call only from a certain direction (left-top,
top-right, right-bottom, bottom-left, respectively).
The robot vacuum cleaner will automatically turn where the
carousel directs it.

## What to do

The game is turn-based, every second the server sends your
client (bot) the state of the updated field at the current
moment and waits for a  command to the robot vacuum cleaner
in response. In the next second, the player must have
time to give the command to the robot.
If you do not have time-the robot is standing still.

## Commands

There are several commands: 

* `UP`, `DOWN`, `LEFT`, `RIGHT` - lead to
  the movement of the robot in the specified direction until
  it stops (remember that the direction during the movement
  can only be changed by signs or a "carousel").
* `ACT` - asks the server to restart the level.

## Points

The parameters will change[*](index-md.md#ask) as the game progresses.

## Cases

## <a id="ask"></a> Ask Sensei

You can always see the settings of the current game
[here](/codenjoy-contest/rest/settings/player).
Please ask Sensei about current game settings. You can find Sensei in
the chat that the organizers have provided to discuss issues.

## Hints

The first task is to write a websocket client that will
connect to the server. Then make the hero obey the command.
Thus, the player will be prepared back to the main game.
The main task is to play a meaningful game and win.

## Clients and API

The client code does not give a considerable handicap to gamers because
you should spend time to puzzle out the code. However, it is pleasant
to note that the logic of communication with the server plus some high
level API for working with the board are implemented already.

* `Solver`
  An empty class with one method — you'll have to fill it with smart logic.
* `Direcion`
  Possible commands for this game.
* `Point`
  `x`, `y` coordinates.
* `Element`
  Type of the element on the board.
* `Board`
  Еncapsulating the line with useful methods for searching
  elements on the board. The following methods can be found in the board:
* `int boardSize();`
  Size of the board
* `boolean isAt(Point point, Element element);`
  Whether the given element has given coordinate?
* `boolean isAt(Point point, Collection<Element>elements);`
  Whether any object from the given set is located in given coordinate?
* `boolean isNear(Point point, Element element);`
  Whether the given element is located near the cell with the given coordinate?
* `int countNear(Point point, Element element);`
  How many elements of the given type exist around the cell with given coordinate?
* `Element getAt(Point point);`
  Element in the current cell.
* etc...

## Want to host an event?

It's an open source game. To implement your version of it,
to fix bugs and to add any other logic simply
[fork it](https://github.com/codenjoyme/codenjoy.git).
All instructions are in Readme.md file, you'll know what to do next once you read it.

If you have any questions reach me in [skype alexander.baglay](skype:alexander.baglay)
or email [apofig@gmail.com](mailto:apofig@gmail.com).

Good luck and may the best win!