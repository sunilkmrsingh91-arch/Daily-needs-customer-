package com.example.data

import com.example.model.Product

object SampleData {
  val categories = listOf(
    "Grocery",
    "Snacks",
    "Biscuits",
    "Dairy Products",
    "Beverages",
    "Fruits & Vegetables",
    "Personal Care",
    "Household Items",
    "Bakery",
    "Chocolates"
  )

  val products = listOf(
    // Grocery
    Product(
      id = "g1",
      name = "Aashirvaad Superior MP Atta",
      category = "Grocery",
      price = 340.0,
      mrp = 395.0,
      unit = "10 kg",
      description = "Made from the best quality wheat grains, harvested from the central provinces of India.",
      rating = 4.6f,
      reviewCount = 342,
      isBestSeller = true,
      isPopular = true,
      imageEmoji = "🌾"
    ),
    Product(
      id = "g2",
      name = "Fortune Sunite Sunflower Oil",
      category = "Grocery",
      price = 145.0,
      mrp = 175.0,
      unit = "1 Ltr",
      description = "Light and healthy cooking oil, enriched with vitamins A, D, and E.",
      rating = 4.5f,
      reviewCount = 210,
      isBestSeller = true,
      isPopular = true,
      imageEmoji = "🌻"
    ),
    Product(
      id = "g3",
      name = "Tata Salt Iodized",
      category = "Grocery",
      price = 28.0,
      mrp = 30.0,
      unit = "1 kg",
      description = "Vacuum evaporated iodized salt for pure taste and health.",
      rating = 4.8f,
      reviewCount = 520,
      isBestSeller = true,
      imageEmoji = "🧂"
    ),
    Product(
      id = "g4",
      name = "India Gate Basmati Rice",
      category = "Grocery",
      price = 185.0,
      mrp = 220.0,
      unit = "1 kg",
      description = "Aged premium long-grain basmati rice with exquisite aroma.",
      rating = 4.7f,
      reviewCount = 180,
      isBestSeller = true,
      imageEmoji = "🍚"
    ),
    Product(
      id = "g5",
      name = "Toor Dal (Arhar Dal)",
      category = "Grocery",
      price = 148.0,
      mrp = 165.0,
      unit = "1 kg",
      description = "Unpolished protein-rich split yellow pigeon peas.",
      rating = 4.4f,
      reviewCount = 95,
      imageEmoji = "🫘"
    ),

    // Snacks
    Product(
      id = "s1",
      name = "Haldiram's Nagpur Bhujia",
      category = "Snacks",
      price = 95.0,
      mrp = 110.0,
      unit = "400 g",
      description = "Crispy and spicy traditional Indian snack made with dew bean flour and spices.",
      rating = 4.7f,
      reviewCount = 412,
      isBestSeller = true,
      isPopular = true,
      imageEmoji = "🍟"
    ),
    Product(
      id = "s2",
      name = "Kurkure Masala Munch",
      category = "Snacks",
      price = 20.0,
      mrp = 20.0,
      unit = "90 g",
      description = "Crunchy puffed corn snack with a burst of Indian masala flavor.",
      rating = 4.3f,
      reviewCount = 150,
      isPopular = true,
      imageEmoji = "🍿"
    ),
    Product(
      id = "s3",
      name = "Lay's India's Magic Masala",
      category = "Snacks",
      price = 30.0,
      mrp = 35.0,
      unit = "73 g",
      description = "Crispy potato chips seasoned with aromatic Indian spices.",
      rating = 4.6f,
      reviewCount = 280,
      isBestSeller = true,
      imageEmoji = "🥔"
    ),

    // Biscuits
    Product(
      id = "b1",
      name = "Parle-G Glucose Biscuits",
      category = "Biscuits",
      price = 10.0,
      mrp = 10.0,
      unit = "250 g",
      description = "India's favorite glucose biscuit, delicious and nutritious for all ages.",
      rating = 4.9f,
      reviewCount = 1250,
      isBestSeller = true,
      isPopular = true,
      imageEmoji = "🍪"
    ),
    Product(
      id = "b2",
      name = "Britannia Good Day Cashew",
      category = "Biscuits",
      price = 35.0,
      mrp = 40.0,
      unit = "200 g",
      description = "Rich cookies loaded with real cashew nuts and butter.",
      rating = 4.7f,
      reviewCount = 310,
      isPopular = true,
      imageEmoji = "🍪"
    ),
    Product(
      id = "b3",
      name = "Sunfeast Dark Fantasy Choco Fills",
      category = "Biscuits",
      price = 60.0,
      mrp = 75.0,
      unit = "150 g",
      description = "Luxurious baked cookies with luscious liquid chocolate filling inside.",
      rating = 4.8f,
      reviewCount = 420,
      isSpecialOffer = true,
      imageEmoji = "🍫"
    ),

    // Dairy Products
    Product(
      id = "d1",
      name = "Amul Taaza Homogenized Milk",
      category = "Dairy Products",
      price = 28.0,
      mrp = 28.0,
      unit = "500 ml",
      description = "Pure and fresh pasteurized toned milk from Amul.",
      rating = 4.9f,
      reviewCount = 890,
      isBestSeller = true,
      isPopular = true,
      imageEmoji = "🥛"
    ),
    Product(
      id = "d2",
      name = "Amul Butter - Pasteurised",
      category = "Dairy Products",
      price = 285.0,
      mrp = 295.0,
      unit = "500 g",
      description = "Delicious, creamy butter made from pure milk fat.",
      rating = 4.9f,
      reviewCount = 760,
      isBestSeller = true,
      imageEmoji = "🧈"
    ),
    Product(
      id = "d3",
      name = "Amul Masti Curd (Dahi)",
      category = "Dairy Products",
      price = 35.0,
      mrp = 38.0,
      unit = "400 g",
      description = "Creamy, thick, and delicious set curd made from pure cow milk.",
      rating = 4.6f,
      reviewCount = 310,
      imageEmoji = "🥣"
    ),
    Product(
      id = "d4",
      name = "Amul Pure Cow Ghee",
      category = "Dairy Products",
      price = 335.0,
      mrp = 365.0,
      unit = "500 ml",
      description = "Rich aroma and granular texture traditional cow ghee.",
      rating = 4.8f,
      reviewCount = 450,
      isSpecialOffer = true,
      imageEmoji = "🏺"
    ),

    // Beverages
    Product(
      id = "bev1",
      name = "Tata Tea Gold Leaf Tea",
      category = "Beverages",
      price = 315.0,
      mrp = 360.0,
      unit = "500 g",
      description = "Blend of fine Assam teas with gentle long leaves for rich aroma.",
      rating = 4.7f,
      reviewCount = 380,
      isBestSeller = true,
      imageEmoji = "☕"
    ),
    Product(
      id = "bev2",
      name = "Bru Instant Coffee",
      category = "Beverages",
      price = 180.0,
      mrp = 205.0,
      unit = "100 g",
      description = "Fine blend of plantation and robusta coffee beans for rich coffee experience.",
      rating = 4.5f,
      reviewCount = 215,
      imageEmoji = "☕"
    ),
    Product(
      id = "bev3",
      name = "Real Fruit Power Mixed Fruit Juice",
      category = "Beverages",
      price = 120.0,
      mrp = 140.0,
      unit = "1 Ltr",
      description = "Made from goodness of 9 delicious fruits with no added preservatives.",
      rating = 4.6f,
      reviewCount = 190,
      isSpecialOffer = true,
      imageEmoji = "🧃"
    ),
    Product(
      id = "bev4",
      name = "Coca-Cola Cold Drink",
      category = "Beverages",
      price = 90.0,
      mrp = 99.0,
      unit = "2.25 Ltr",
      description = "Refreshing carbonated soft drink to uplift your mood.",
      rating = 4.4f,
      reviewCount = 160,
      imageEmoji = "🥤"
    ),

    // Fruits & Vegetables
    Product(
      id = "fv1",
      name = "Fresh Fresh Onions (Pyaz)",
      category = "Fruits & Vegetables",
      price = 35.0,
      mrp = 45.0,
      unit = "1 kg",
      description = "Freshly harvested crisp red onions, essential for Indian cooking.",
      rating = 4.3f,
      reviewCount = 230,
      isBestSeller = true,
      imageEmoji = "🧅"
    ),
    Product(
      id = "fv2",
      name = "Fresh Potatoes (Aloo)",
      category = "Fruits & Vegetables",
      price = 28.0,
      mrp = 35.0,
      unit = "1 kg",
      description = "Clean, farm-fresh potatoes with thin skin.",
      rating = 4.4f,
      reviewCount = 290,
      imageEmoji = "🥔"
    ),
    Product(
      id = "fv3",
      name = "Fresh Cavendish Bananas",
      category = "Fruits & Vegetables",
      price = 60.0,
      mrp = 70.0,
      unit = "1 Dozen",
      description = "Sweet and energetic ripe yellow bananas.",
      rating = 4.6f,
      reviewCount = 140,
      imageEmoji = "🍌"
    ),
    Product(
      id = "fv4",
      name = "Shimla Apples",
      category = "Fruits & Vegetables",
      price = 160.0,
      mrp = 200.0,
      unit = "1 kg",
      description = "Crisp, juicy, and sweet red apples from the hills of Himachal.",
      rating = 4.7f,
      reviewCount = 210,
      isSpecialOffer = true,
      imageEmoji = "🍎"
    ),

    // Personal Care
    Product(
      id = "pc1",
      name = "Colgate Strong Teeth Toothpaste",
      category = "Personal Care",
      price = 115.0,
      mrp = 130.0,
      unit = "200 g",
      description = "Provides 2x stronger teeth and complete oral care protection.",
      rating = 4.8f,
      reviewCount = 450,
      isBestSeller = true,
      imageEmoji = "🪥"
    ),
    Product(
      id = "pc2",
      name = "Dove Hair Fall Rescue Shampoo",
      category = "Personal Care",
      price = 320.0,
      mrp = 375.0,
      unit = "340 ml",
      description = "Nourishes hair from roots to tips to reduce hair fall up to 98%.",
      rating = 4.6f,
      reviewCount = 310,
      imageEmoji = "🧴"
    ),
    Product(
      id = "pc3",
      name = "Dettol Original Bathing Soap",
      category = "Personal Care",
      price = 140.0,
      mrp = 160.0,
      unit = "4 x 125 g",
      description = "Trusted germ protection soap for healthy and protected skin.",
      rating = 4.9f,
      reviewCount = 590,
      imageEmoji = "🧼"
    ),

    // Household Items
    Product(
      id = "h1",
      name = "Surf Excel Easy Wash Detergent Powder",
      category = "Household Items",
      price = 145.0,
      mrp = 165.0,
      unit = "1 kg",
      description = "Removes tough stains easily in just one wash with superior fragrance.",
      rating = 4.7f,
      reviewCount = 380,
      isBestSeller = true,
      imageEmoji = "✨"
    ),
    Product(
      id = "h2",
      name = "Vim Dishwash Liquid Gel",
      category = "Household Items",
      price = 105.0,
      mrp = 120.0,
      unit = "750 ml",
      description = "Power of lemons that cleans tough grease and leaves sparkling clean utensils.",
      rating = 4.8f,
      reviewCount = 610,
      isPopular = true,
      imageEmoji = "🍋"
    ),
    Product(
      id = "h3",
      name = "Lizol Disinfectant Floor Cleaner",
      category = "Household Items",
      price = 195.0,
      mrp = 230.0,
      unit = "975 ml",
      description = "Kills 99.9% of germs and leaves floors sparkling clean and fragrant.",
      rating = 4.8f,
      reviewCount = 340,
      imageEmoji = "🧹"
    ),

    // Bakery
    Product(
      id = "bk1",
      name = "English Oven Whole Wheat Bread",
      category = "Bakery",
      price = 45.0,
      mrp = 50.0,
      unit = "400 g",
      description = "Soft and nutritious 100% whole wheat bread for healthy breakfasts.",
      rating = 4.5f,
      reviewCount = 270,
      isBestSeller = true,
      imageEmoji = "🍞"
    ),
    Product(
      id = "bk2",
      name = "Monginis Fruit Cake",
      category = "Bakery",
      price = 110.0,
      mrp = 130.0,
      unit = "250 g",
      description = "Delicious spongy cake studded with tutti-frutti and dry fruits.",
      rating = 4.6f,
      reviewCount = 180,
      imageEmoji = "🍰"
    ),
    Product(
      id = "bk3",
      name = "Britannia Milk Rusk",
      category = "Bakery",
      price = 50.0,
      mrp = 58.0,
      unit = "300 g",
      description = "Crunchy and crispy toast baked with real milk goodness.",
      rating = 4.4f,
      reviewCount = 150,
      imageEmoji = "🥖"
    ),

    // Chocolates
    Product(
      id = "c1",
      name = "Cadbury Dairy Milk Silk",
      category = "Chocolates",
      price = 175.0,
      mrp = 190.0,
      unit = "150 g",
      description = "Smooth and creamy milk chocolate that melts in your mouth.",
      rating = 4.9f,
      reviewCount = 980,
      isBestSeller = true,
      isPopular = true,
      isSpecialOffer = true,
      imageEmoji = "🍫"
    ),
    Product(
      id = "c2",
      name = "KitKat 4-Finger Chocolate Bar",
      category = "Chocolates",
      price = 30.0,
      mrp = 35.0,
      unit = "37.3 g",
      description = "Crispy wafer fingers covered in delicious milk chocolate.",
      rating = 4.7f,
      reviewCount = 430,
      imageEmoji = "🍫"
    ),
    Product(
      id = "c3",
      name = "Ferrero Rocher Hazelnut Chocolates",
      category = "Chocolates",
      price = 499.0,
      mrp = 595.0,
      unit = "16 pcs",
      description = "Crispy hazelnut and milk chocolate covered specialty chocolates.",
      rating = 4.9f,
      reviewCount = 310,
      isSpecialOffer = true,
      imageEmoji = "🎁"
    )
  )
}
