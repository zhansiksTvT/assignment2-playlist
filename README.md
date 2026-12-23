Assignment 2. Playlist

1. What the program does

This is a small music app. It has three classes: Artist, Song, and Playlist.

An artist does not change. A song has a number of plays and likes. A playlist has songs in order. One song can be in two or more playlists.



2. How to compile and run

javac -d out src/*.java
java -cp out Main
java -cp out LabTests

Main output:

![Main output](docs/screenshots/main.png)



All tests pass:

![Tests](docs/screenshots/tests.png)



3. Questions

Why may getArtist() return the object itself, while getSongs() must return a new array?
getArtist() returns the same Artist object because it does not change. getSongs() returns a new array to protect the original songs.


Why is the link between Playlist and Song an aggregation?
A Song can exist without a Playlist. Also, one Song can be in different playlists. This is aggregation.

One bug I met and how I fixed it
I had a problem with the songs array. I fixed it by making a new array. After that, the original playlist data was safe.

4. AI use

I used AI only for help and hints. It helped me understand some parts of the task and find solutions to problems. I also used it to check my ideas.