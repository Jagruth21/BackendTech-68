package com.Application;

import java.util.Scanner;

public class Restaurant_List { // OPEN CLASS TAG
	static double total = 0;
	static String bill = " ";
	static double n;
	static double sum = 0;

	public static void main(String[] args) { // OPEN MAIN METHOD TAG
		Scanner sc = new Scanner(System.in);
		String yn = " ";
		System.out.println("════════════════════════════════════════════");
		System.out.println("        🍴 WELCOME TO ROYAL RESTAURANT 🍴");
		System.out.println("════════════════════════════════════════════");
		System.out.println("📋 ------ THE LISTED ITEMS IN MENU ------ 📋");
//		double total = 0;// to calculate the total final bill
		do { // OPEN DO TAG
			String Chicken_Items =
					"════════ 🍗 CHICKEN ITEMS 🍗 ════════\n" +
					"🍗 CHICKEN-65              ₹120\n" +
					"🍗 CHICKEN CURRY           ₹200\n" +
					"🍗 CHICKEN FRY             ₹150\n" +
					"🍗 CHILLI CHICKEN          ₹190" ;

			String Mutton_Items =
					"════════ 🥩 MUTTON ITEMS 🥩 ════════\n" +
					"🥩 MUTTON CURRY           ₹320\n" +
					"🥩 MUTTON FRY             ₹350\n" +
					"🥩 MUTTON LIVER           ₹290\n" +
					"🥩 BOTI                   ₹300" ;

			String Chicken_Biryani =
					"════════ 🍚 CHICKEN BIRYANI 🍚 ════════\n" +
					"🍚 CHICKEN BIRYANI SINGLE                 ₹99\n" +
					"🍚 CHICKEN BIRYANI FRYPIECE               ₹150\n" +
					"🍚 CHICKEN BIRYANI JUMBO                  ₹250\n" +
					"🍚 CHICKEN BIRYANI FAMILY PACK            ₹350";

			String Mutton_Biryani =
					"════════ 🍛 MUTTON BIRYANI 🍛 ════════\n" +
					"🍛 MUTTON BIRYANI SINGLE                 ₹120\n" +
					"🍛 MUTTON BIRYANI FULL                   ₹260\n" +
					"🍛 MUTTON BIRYANI JUMBO                  ₹299\n" +
					"🍛 MUTTON BIRYANI FAMILY PACK            ₹400" ;

			System.out.println("-----------------------------------------");
			System.out.println("👉 ENTER 1️  FOR 🍗 CHICKEN ITEMS");
			System.out.println("👉 ENTER 2️  FOR 🥩 MUTTON ITEMS");
			System.out.println("👉 ENTER 3️  FOR 🍚 CHICKEN BIRYANI");
			System.out.println("👉 ENTER 4️  FOR 🍛 MUTTON BIRYANI");
			System.out.println("-----------------------------------------");
			String CHECK_ITEMS = sc.next();

			switch (CHECK_ITEMS) { // OPEN MAIN SWITCH TAG
			case "1" -> { // OPEN MAIN CASE TAG
				System.out.println("-------------------------------------------------");
				System.out.println("👉 Enter your choice...!");
				switch (CHECK_ITEMS) {
				case "1" -> {
					System.out.println(Chicken_Items);
					System.out.println("-------------------------------------------------");
					System.out.println("SELECT ANY CHICKEN ITEMS WITH THEIR FIRST CHARACTERS::");
					String c_items = sc.next();
					if (c_items.contains("65")) {
						c_items = "c65";
					}
//					else if(c_items.contains("curry")) {
//						c_items="c curry";
//					}else if(c_items.contains("cfry")) {
//						c_items="cfry";
//					}
					else if (c_items.contains("chilli")) {
						c_items = "chillic";
					}
					switch (c_items) {
					case "c65", "chic65", "chi65", "CHICKEN65", "chicken65", "chick65","C65": {
						int price = 120;
						System.out.println("ENTER QUANTITY:");
						n = sc.nextDouble();
						sum += price * n;
						bill += "\n🍗 CHICKEN-65\t\t₹" + (price * n);
						System.out.println("CHICKEN-65 per plate = " + price);
						break;
					}
					case "ccurry", "curryc", "chickencurry", "CHICKENCURRY", "chiccurry", "cc","CC","CCURRY": {
						int price = 200;
						System.out.println("ENTER QUANTITY:");
						n = sc.nextDouble();
						sum += price * n;
						bill += "\n🍗 CHICKEN CURRY\t\t₹" + (price * n);
						System.out.println("CHICKEN CURRY per plate = " + price);
						break;
					}
					case "cfry", "ChieckenFry", "chickenfry", "chicfry", "chifry", "chickfry", "cf","CF","CFRY": {
						int price = 150;
						System.out.println("ENTER QUANTITY:");
						n = sc.nextDouble();
						sum += price * n;
						bill += "\n🍗 CHICKEN FRY\t\t₹" + (price * n);
						System.out.println("CHICKEN FRY per plate = " + price);
						break;
					}
					case "chillic", "chickenchilli", "CHILLICHICKEN", "CChilli": {
						int price = 190;
						System.out.println("ENTER QUANTITY:");
						n = sc.nextDouble();
						sum += price * n;
						bill += "\n🍗 CHILLI CHICKEN\t\t₹" + (price * n);
						System.out.println("CHILLI CHICKEN per plate = " + price);
						break;
					}
					default: {
						System.out.println("----------------------------------");
						System.out.println("❌ ENTER VALID INPUT ❌");
						System.out.println("----------------------------------");
						break;
					}

					}// CLOSED NESTED INNER FIRST SWITCH TAG

				} // CLOSED NESTED FIRST CASE TAG
				}// CLOSED NESTED FIRST SWITCH TAG

			} // CLOSED MAIN CASE 1 TAG
			case "2" -> {
				System.out.println(Mutton_Items);
				System.out.println("-------------------------------------------------");
				System.out.println("👉 Enter your choice...!");
				System.out.println("-------------------------------------------------");
				System.out.println("SELECT ANY MUTTON ITEMS WITH THEIR FIRST CHARACTERS::");
				String m_items = sc.next();
				if (m_items.contains("b")) {
					m_items = "b";
				}
				switch (m_items) {
				case "mcurry", "MUTTONCURRY", "currym", "muttoncurry", "muttcurry", "mucurry", "mc","MC": {
					int price = 320;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🥩 MUTTON CURRY\t\t\t₹" + (price * n);
					System.out.println("MUTTON CURRY per plate = " + price);
					break;
				}
				case "mfry", "frym", "muttonfry", "MUTTONFRY", "muttfry", "mf","MFRY","MF": {
					int price = 350;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🥩 MUTTON FRY\t\t\t₹" + (price * n);
					System.out.println("MUTTON FRY per plate = " + price);
					break;
				}
				case "liver", "muttonliver", "muttliver", "ml", "mutliv","ML","MLIV": {
					int price = 290;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🥩 MUTTON LIVER\t\t\t₹" + (price * n);
					System.out.println("MUTTON LIVER per plate = " + price);
					break;
				}
				case "boti", "BOTI", "Boti", "bti", "b": {
					int price = 300;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🥩 BOTI\t\t\t₹" + (price * n);
					System.out.println("BOTI per plate = " + price);
					break;
				}
				default: {
					System.out.println("----------------------------------");
					System.out.println("❌ ENTER VALID INPUT ❌");
					System.out.println("----------------------------------");
					break;
				}
				} // CLOSED NESTED INNER SECOND CASE TAG
			} // CLOSED NESTED INNER FIRST SWITCH TAG
			case "3" -> {
				System.out.println(Chicken_Biryani);
				System.out.println("-------------------------------------------------");
				System.out.println("👉 Enter your choice...!");
				System.out.println("-------------------------------------------------");
				System.out.println("SELECT ANY  CHICKEN BIRYANI ITEMS WITH THEIR FIRST CHARACTERS::");
				String cb_items = sc.next();
				switch (cb_items) {
				case "cb", "chickenb", "cbiry", "chicbir", "CHICKENB","CBS","cbs": {
					int price = 99;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🍚 CHICKEN BIRYANI\t₹" + (price * n);
					System.out.println("CHICKEN BIRYANI SINGLE = " + price);
					break;
				}
				
				case "cfb", "cfbiryani", "chicfryb", "cfrypiecebiryani", "chicfb", "CHICKENFRYPIECE","CFB","CFPB","cfpb": {
					int price = 150;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🍚 CHICKEN FRYPIECE BIRYANI\t₹" + (price * n);
					System.out.println("CHICKEN FRYPIECE BIRYANI = " + price);
					break;
				}
				case "cbj", "cbjumbo", "CBJ", "CHICBIRYANIJUMBO", "chicjum","cjumbo","CJUMBO","cj","CJ": {
					int price = 250;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🍚 CHICKEN BIRYANI JUMBO\t₹" + (price * n);
					System.out.println("CHICKEN BIRYANI JUMBO = " + price);
					break;
				}
				case "cfp", "chickenfp", "chickenbiryanifp", "chicfamily", "CHICKENBFAMILY", "CFAMILY", "cfamilypack","CBFP","cbfp","cfamily": {
					int price = 350;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🍚 CHICKEN BIRYANI FAMILYPACK\t₹" + (price * n);
					System.out.println("CHICKEN BIRYANI FAMILYPACK = " + price);
					break;
				}
				default: {
					System.out.println("----------------------------------");
					System.out.println("❌ ENTER VALID INPUT ❌");
					System.out.println("----------------------------------");
					break;
				}
				} // switch closed tag

			} // case 3 closed tag
			case "4" -> {
				System.out.println(Mutton_Biryani);
				System.out.println("-------------------------------------------------");
				System.out.println("👉 Enter your choice...!");
				System.out.println("-------------------------------------------------");
				System.out.println("SELECT ANY MUTTON BIRYANI ITEMS WITH THEIR FIRST CHARACTERS:");
				String mb_items = sc.next();
				switch (mb_items) {
				case "mbs", "muttonbiryanisingle", "MUTTONSINGLE", "MUTTONSB", "muttonsingle", "msingle", "mbiryani","MBS": {
					int price = 120;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🍛 MUTTON BIRYANI SINGLE\t₹" + (price * n);
					System.out.println("MUTTON BIRYANI SINGLE = " + price);
					break;
				}
				
				case "mbf", "muttonfull", "MUTTONFULL", "MUTTONBIRYANIFULL", "muttonbiryanifull", "mfull", "mf","MF","MBF": {
					int price = 260;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🍛 MUTTON BIRYANI FULL\t₹" + (price * n);
					System.out.println("MUTTON BIRYANI FULL = " + price);
					break;
				}
				case "mbj", "muttonbiryanijumbo", "MUTTONBIRYANIJUMBO", "MUTTONJUMBO", "muttonjumbo", "mj", "mjumbo","MBJ": {
					int price = 299;
					System.out.println("ENTER QUANTITY:" + price);
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🍛 MUTTON BIRYANI JUMBO\t₹" + (price * n);
					System.out.println("MUTTON BIRYANI JUMBO = " + price);
					break;
				}
				case "mbfp", "muttonfamilypack", "MUTTONFAMILYPACK", "MUTTONFAMILY", "muttonfamily", "mfamily",
						"mfpack", "mfp","MBFP","MFP": {
					int price = 400;
					System.out.println("ENTER QUANTITY:");
					n = sc.nextDouble();
					sum += price * n;
					bill += "\n🍛 MUTTON BIRYANI FMILYPACK\t₹" + (price * n);
					System.out.println("MUTTON BIRYANI FAMILYPACK = " + price);
					break;
				}
				default: {
					System.out.println("----------------------------------");
					System.out.println("❌ ENTER VALID INPUT ❌");
					System.out.println("----------------------------------");
					break;
				}
				}
			}
			default -> {
				System.out.println("----------------------------------");
				System.out.println("❌ ENTER VALID INPUT ❌");
				System.out.println("----------------------------------");
			}

			} // CLOSED MAIN SWITCH TAG

			System.out.println("\"🛒 DO YOU WANT TO CONTINUE..? 👉 PRESS Y FOR YES | N FOR NO\"");
			yn = sc.next();
		} // CLOSED DO TAG
		while (yn.equalsIgnoreCase("Y"));
		display();
		sc.close();
	} // CLOSED MAIN METHOD TAG

	static void display() {
		System.out.println();
		System.out.println("════════════════════════════════════════════");
		System.out.println("              🧾 BILL STATEMENT 🧾");
		System.out.println("════════════════════════════════════════════");
		System.out.println("📌 ITEMS\t\t\t💰 PRICE");
		System.out.println("--------------------------------------------");
		System.out.println(bill);
		System.out.println("--------------------------------------------");
		System.out.println("💵 TOTAL BILL AMOUNT:\t₹" + sum);
		System.out.println("════════════════════════════════════════════");
		System.out.println("🙏 THANK YOU – VISIT AGAIN 🙏");
		System.out.println("════════════════════════════════════════════");
	}
} // CLOSED CLASS TAG
