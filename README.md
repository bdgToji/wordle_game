# A web game built in java spring-boot containing both back-end and front-end in one application
The point of the game is to guess 6 letter words that are based on the series Jujutsu Kaisen, each letterslot is displayed with a collor attached to it after submiting the word.

```(green means the letter is in the right possition, yellow means it's in the word but not in that possition and red means the letter is not in the word at all)```

The words change daily based on the date they have been asigned (the date assignment is done by shuffling the words, adding today's date to the furst and today's date plus 1 to the next)

## URL paths

#### Get all words

```http
GET /words/
```
#### Get todays word

```http
GET /api/words/today
```
