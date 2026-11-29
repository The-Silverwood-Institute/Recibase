package se.reciba.api.recipes

import cats.syntax.option._
import se.reciba.api.model.Ingredient
import se.reciba.api.model.IngredientsBlock
import se.reciba.api.model.Recipe
import se.reciba.api.model.Tag

import java.time.LocalDate

case object BeefRendang extends Recipe {
  val name = "Beef Rendang"
  val createdAt = LocalDate.of(2026, 11, 29)

  override val description: Option[String] =
    "Slow-cooked Indonesian beef curry with coconut milk, whole spices and toasted coconut, served with rice, a cucumber and herb salad, peanuts and lime".some

  override val source: Option[String] =
    "https://www.andy-cooks.com/blogs/recipes/beef-rendang".some

  val tags = Set(
    Tag.AI,
    Tag.Slow,
    Tag.Spicy,
    Tag.Scales,
    Tag.Freezes,
    Tag.BetterNextDay
  )

  val ingredientsBlocks = IngredientsBlock.simple(
    Ingredient("Dried small chillies", "10", "deseeded"),
    Ingredient("Shallots", "4", "chopped"),
    Ingredient("Lemongrass sticks", "2", "white part only, chopped"),
    Ingredient("Garlic cloves", "5", "smashed"),
    Ingredient("Candlenuts", "5"),
    Ingredient("Turmeric", "1cm piece", "peeled"),
    Ingredient("Ginger", "thumb-size piece", "peeled, chopped"),
    Ingredient("Galangal", "thumb-size piece", "peeled, chopped"),
    Ingredient("Sea salt", "1 tsp"),
    Ingredient("Neutral oil", "60ml", "grapeseed, peanut or vegetable"),
    Ingredient(
      "Beef cheeks",
      "1.2kg",
      "silverskin trimmed, cut into 2cm cubes"
    ),
    Ingredient("Cinnamon stick", "1"),
    Ingredient("Star anise", "3"),
    Ingredient("Cloves", "4"),
    Ingredient("Cardamom pods", "4"),
    Ingredient("Kaffir lime leaves", "4"),
    Ingredient("Coconut milk", "400ml"),
    Ingredient("Palm sugar", "1 tbsp"),
    Ingredient("Tamarind paste", "1 tbsp"),
    Ingredient("Shredded coconut", "40g"),
    Ingredient("Baby cucumbers", "4", "halved lengthways and chopped"),
    Ingredient("Coriander leaves", "1/2 cup"),
    Ingredient("Mint leaves", "1/2 cup"),
    Ingredient(
      "Lime wedges, toasted peanuts and steamed rice",
      None,
      None,
      "To serve".some
    )
  )

  val method = List(
    "Blend the chillies, shallots, lemongrass, garlic, candlenuts, turmeric, ginger, galangal, salt and 2 tbsp of the oil to a curry paste.",
    "Heat the remaining oil in a heavy based saucepan over a medium-high heat. Cook the curry paste, stirring, for 5 minutes until fragrant.",
    "Add the cinnamon stick, star anise, cloves, cardamom and lime leaves and cook for a further 2 minutes.",
    "Add the beef and stir until it is coated in the paste, then stir in the coconut milk.",
    "Bring to a very low simmer and cook for 2 hours covered, then a further 30 minutes uncovered, stirring every 15 minutes.",
    "Meanwhile, toast the shredded coconut in a dry frying pan over a medium heat until it is a dark golden colour.",
    "Transfer the coconut to a mortar and pound it into a paste.",
    "Stir the coconut paste into the beef, along with the tamarind and palm sugar. Cook for 5 minutes.",
    "Combine the cucumbers, coriander, mint and a squeeze of lime in a medium bowl.",
    "Serve the curry with steamed rice and the salad, sprinkled with peanuts and with extra lime wedges."
  )
}
