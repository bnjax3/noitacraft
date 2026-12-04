for i in range(10, 20):
    with open(f"wand_0{i}.json", 'w') as file:
        file.write("""{
"parent": "item/generated",
"textures": {
"layer0": "noitacraft:item/wand/wand_0%s"
}
}""" % i)