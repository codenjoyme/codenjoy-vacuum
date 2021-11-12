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
found [here](../../../resources/vacuum/user/clients.zip)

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

Player has to [registers on the server](../../../register?gameName=sample)
using their email address.

Next, you need to connect [from code](../../../resources/sample/user/clients.zip)
to the server via a websocket. This is a Maven project and
it is suitable for playing in JVM languages. How to run it
see in the root of the project in the file README.txt.

For other languages, you will have to write your client
(and then search with us by email:
apofig@gmail.com)

Address to connect to the game on the server http://codenjoy.com:

<pre>ws://codenjoy.com:80/codenjoy-contest/ws?user=[user]&code=[code]</pre>

Address for connecting to the game on a server deployed on a local network:

<pre>ws://[server]:8080/codenjoy-contest/ws?user=[user]&code=[code]</pre>

Here [server] - the ip address of the server, [user] - the id
of the player, and [code] - your security token, his you
you can get it from the address book
browser lines after registration / login

After connecting, the client will regularly (every second)
receive a string characters — with the encoded state of
the field. The format is as follows:

`^board=(.*)$`

You can use this regular expression to extract a board from
the resulting string. Here is an example of a string
from the server:

<pre>Board=###########*O#┌**#*##*##*#*#*##****#*#*#######***##*O******##╥#*###**##*#*###**##**←###**###########</pre>

The length of the string is equal to the area of the field.
If you insert a hyphen character strings every
`sqrt(length(string))` characters, then you will get a readable
field image:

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
in the upper left corner and has the coordinate [9, 0].
The first character of the last line is at the origin [0, 0].
In this example, the position of the robot vacuum cleaner
(symbol O) is [8, 1].

[Interpretation of characters](elements.md)

SWITCH_* - The direction indicators. They can be entered from any direction,
but the robot will automatically change the direction of
movement according to the pointer. Directions to the index
it is not subject to a fine. The pointer can't be dusty.

LIMITER_* - Traffic limiters that can only be entered from a certain
direction (on the left, right, top, bottom, left and right,
bottom and top, respectively.) Driving on the limiters is
not subject to a fine. The limiter cannot be dusted.

ROUNDABOUT_*_* - "Carousels" - platforms that work both as limiters and as signposts
when passing through through the carousel, she turns in a clockwise
direction. You can call only from a certain direction (left-top,
top-right, right-bottom, bottom-left, respectively).
The robot vacuum cleaner will automatically turn where the
carousel directs it.

The game is turn-based, every second the server sends your
client (bot) the state of the updated field at the current
moment and waits for a  command to the robot vacuum cleaner
in response. In the next second, the player must have
time to give the command to the robot.
If you do not have time-the robot is standing still.

There are several commands: UP, DOWN, LEFT, RIGHT-lead to
the movement of the robot in the specified direction until
it stops (remember that the direction during the movement
can only be changed by signs or a " carousel"),
ACT-asks the server to restart the level.

The first task is to write a websocket client that will
connect to the server. Then make the hero obey the command.
Thus, the player will be prepared back to the main game.
The main task is to play a meaningful game and win.