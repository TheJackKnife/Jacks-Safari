# Opening the Jack's Safari Guide (right-click) unlocks the Jack's Safari advancement tab.
# The main hand opens first, so the off hand only counts when the main hand is not a written book.
execute as @a[scores={wildlife_book_read=1..}] if items entity @s weapon.mainhand minecraft:written_book[minecraft:written_book_content~{title:"Jack's Safari Guide",author:"Wolfe's MC Expanded"}] run advancement grant @s only wildlifespotter:spotting/root
execute as @a[scores={wildlife_book_read=1..}] unless items entity @s weapon.mainhand minecraft:written_book if items entity @s weapon.offhand minecraft:written_book[minecraft:written_book_content~{title:"Jack's Safari Guide",author:"Wolfe's MC Expanded"}] run advancement grant @s only wildlifespotter:spotting/root
scoreboard players reset @a[scores={wildlife_book_read=1..}] wildlife_book_read
