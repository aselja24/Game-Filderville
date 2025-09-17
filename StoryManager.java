import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

// Класс для управления сюжетом
class StoryManager {
    private List<StoryNode> nodes;
    private Player player;
    private int currentNodeId;
    private int gold;
    private boolean gameOver;
    private Map<String, Boolean> inventory;

    private GameScreenController controller;

    public void setController(GameScreenController controller) {
        this.controller = controller;
    }

    public StoryManager(Player player, GameScreenController controller) {
        this.player = player;
        this.nodes = new ArrayList<>();
        this.currentNodeId = 0;
        this.gold = 0;
        this.gameOver = false;
        this.inventory = new HashMap<>();
        this.controller = controller; // Установка контроллера
        initializeStory();
    }

    // Инициализация сюжета
    private void initializeStory() {

        // Начало
        StoryNode node0 = new StoryNode(0,
                "\"The village of Filderville... Once envisioned as a thriving merchant settlement, it now barely manages to stay a float. " +
                        "The houses are dilapidated, the roads are caked with mud, and the air carries the scent of smoke and dampness.The villagers survive through hunting and trading furs. " +
                        "But lately, poverty has been joined by fear. People have been disappearing — found dead, mutilated, as if torn apart by inhuman force.\n\n" +
                        "You are an adventurer looking for work. In the tavern  \"The Last Sip,\" a notice hangs: \"Wanted: a brave soul for a dangerous task. Reward — negotiable.\". " +
                        "No amount, no details. But in places like Filderville, even a shady contract is better than nothing.\n\n" +
                        "You sit at a rough wooden table, sipping warm mead, when a stout man with a greying beard and tired eyes approaches you." +
                        "This is Gartes — the tavern owner and, apparently, the one who posted the notice.\n\n" +
                        "\"So... You're the brave one who answered my call?\"");
        node0.addChoice(new Choice("Yes. But first, I'd like to know exactly what I'm supposed to be fighting.", 1));
        node0.addChoice(new Choice("Depends on how much you're willing to pay.", 2));
        nodes.add(node0);
        node0.setController(this.controller);

        // Подробности задания
        StoryNode node1 = new StoryNode(1,
                "Gartes: \"An honest approach. Well then... You see, our village is slowly dying. And not just because of poverty." +
                        "For the past six months, something has been killing people. First it was the livestock, then the hunters..." +
                        "And now even those who just went out to gather firewood." +
                        "All that's left are rumors and fear..\"");
        node1.addChoice(new Choice("What kind of rumors?", 3));
        node1.addChoice(new Choice("Why hasn't anyone dealt with this before?", 4));
        nodes.add(node1);
        node1.setController(this.controller);

        // Переговоры об оплате
        StoryNode node2 = new StoryNode(2,
                "Gartes: \"Straightforward... Well, we do have some money. We're not rich, but we can gather 100 gold. That's all we can offer.\"");
        node2.addChoice(new Choice("That's not much. What else can you give?", 5, "persuasion", 15,
                "Gartes: \"Fine, I’m willing to add another 10 gold. But if that’s still not enough for you — you can walk away!\"",
                "Gartes: \"I can’t offer more, you must understand...\"", 6, 7, 0, 10, null, null));
        node2.addChoice(new Choice("Alright, tell me the details.", 8));
        nodes.add(node2);
        node2.setController(this.controller);

        StoryNode node3 = new StoryNode(3,
                "Gartes: \"They say it's the Brooks' shadow. The elder turned to drink, the younger grew bitter. Their mansion stands on the edge of town, half-ruined... " +
                        "Maybe it's spirits, maybe a beast. But one thing’s clear — if this isn’t stopped, Filderville is doomed.\"");
        node3.addChoice(new Choice("Continue the conversation", 9));
        nodes.add(node3);


        StoryNode node4 = new StoryNode(4,
                "Gartes: \"Who could we turn to? The younger Brooks? He grabs a bottle and couldn't care less. " +
                        "The rest of us... we’re no warriors. And Ravencton is far away — and why would they care about us?\"");
        node4.addChoice(new Choice("Continue the conversation", 9));
        nodes.add(node4);

        StoryNode node5 = new StoryNode(5, "");
        nodes.add(node5);
        node5.setController(this.controller);

        StoryNode node6 = new StoryNode(6,
                "Gartes: \"Alright, I’ll add another 10 gold. But if that’s still not enough, you can walk away!\"");
        node6.addChoice(new Choice("Accept the task", 9));
        node6.addChoice(new Choice("Leave", 10));
        nodes.add(node6);
        node6.setController(this.controller);

        StoryNode node7 = new StoryNode(7,
                "Gartes: \"I can’t offer more, you must understand...\"");
        node7.addChoice(new Choice("Alright, tell me the details.", 8));
        node7.addChoice(new Choice("Leave", 10));
        nodes.add(node7);
        node7.setController(this.controller);

        StoryNode node8 = new StoryNode(8,
                "Gartes: \"Thank you. So... Something is wrong in the forest near the old Brooks mansion. " +
                        "People disappear. When we find them... they’re mutilated. We don’t know what it is, but it must be stopped.\"");
        node8.addChoice(new Choice("Continue the conversation", 9));
        nodes.add(node8);
        node8.setController(this.controller);

        StoryNode node9 = new StoryNode(9,
                "Gartes leans back in his chair, his face lit by the dim glow of an oil lamp. " +
                        "He looks exhausted, but there’s firm resolve in his eyes. He believes you are Filderville’s last hope.\n\n" +
                        "Outside, the wind howls. Somewhere in the darkness, among crooked houses and the gloomy forest, something lurks... " +
                        "And now it’s up to you to deal with it.");
        node9.addChoice(new Choice("Accept the offer", 11));
        node9.addChoice(new Choice("Refuse the quest", 10));
        nodes.add(node9);

        StoryNode node10 = new StoryNode(10,
                "You refuse the task and leave the tavern. Filderville is left to its fears, and you head off in search of fortune elsewhere.\n\nGame over.");
        nodes.add(node10);

        StoryNode node11 = new StoryNode(11,
                "Gartes hands you a worn map of the village, trembling fingers marking key locations: the tavern, the gravedigger's house, and a few other buildings. " +
                        "The sun is already setting, painting the sky crimson. Night is coming — and with it, so will *it*.\n\n" +
                        "Gartes: \"Alright... Then listen carefully. The last victim was found three days ago near the old Brooks shed. " +
                        "If you want to start investigating — go to the gravedigger. But… if you’re heading out now — be careful. " +
                        "The streets aren’t safe after dark. You can stay here for the night — a room costs 5 silver. But if you're in a hurry... well, good luck.\"");
        node11.addChoice(new Choice("Tell me more about the Brooks mansion", 12));
        node11.addChoice(new Choice("Where was the last victim found?", 13));
        node11.addChoice(new Choice("Stay the night at the tavern", 14));
        node11.addChoice(new Choice("Go to the gravedigger", 19));
        node11.addChoice(new Choice("I want an advance — 50 gold", 15, "persuasion", 13,
                "Gartes: \"Fine... 30 gold. But only because you remind me of my son.\"",
                "Gartes: \"50 gold? The whole village doesn't earn that in a month! You'll get the full amount after.\"", 16, 17, 0, 30, "Golden 30", null));
        nodes.add(node11);
        node11.setController(this.controller);

        StoryNode node12 = new StoryNode(12,
                "Gartes (tense): \"The mansion... No one lives there since the fire. But that’s when the strange things started. " +
                        "They say lights are seen in the windows, even though the place is abandoned. And… (he lowers his voice to a whisper) All the victims were somehow connected to it.\"");
        node12.addChoice(new Choice("Return to previous questions", 11));
        nodes.add(node12);

        StoryNode node13 = new StoryNode(13,
                "Gartes (pulls out a dirty handkerchief): \"It happened near the shed with building supplies. The man was found... unnaturally pale. " +
                        "No wounds, no blood — just dead. Kirk forbade anyone to touch the body — says it looks 'not human'.\"");
        node13.addChoice(new Choice("Return to previous questions", 11));
        nodes.add(node13);

        StoryNode node15 = new StoryNode(15, "");
        nodes.add(node15);
        node15.setController(this.controller);

        StoryNode node16 = new StoryNode(16,
                "Gartes: \"Fine... 30 gold. But only because you remind me of my son.\"");
        node16.addChoice(new Choice("Return to previous questions", 11));
        nodes.add(node16);
        node16.setController(this.controller);

        StoryNode node17 = new StoryNode(17,
                "Gartes: \"50 gold? The whole village doesn't earn that in a month! The full sum comes after.\"");
        node17.addChoice(new Choice("Return to previous questions", 11));
        node17.addChoice(new Choice("Refuse the quest", 10));
        nodes.add(node17);
        node17.setController(this.controller);

        StoryNode node18 = new StoryNode(18,
                "Gartes: \"You know what? Go find someone else to work for!\"\n\n" +
                        "Gartes leaves, abandoning you. The quest ends.\n\nGame over.");
        nodes.add(node18);

        StoryNode node19 = new StoryNode(19,
                "You step out onto the deserted street. The air smells of damp earth and smoke. In the distance, a dog howls... or maybe something else. " +
                        "A toppled cart blocks the road, and behind it — a large mottled dog with bristling fur. It growls but doesn’t attack. " +
                        "It seems wounded: there's old, dried blood on its side.");
        node19.addChoice(new Choice("Try to sneak past", 18, "acrobatics", 10,
                "You carefully slip through the ruins without disturbing the dog.",
                "The dog lunges and bites your leg (-1 HP), but you drive it off.", 22, 21, 1, 0, null, null));
        node19.addChoice(new Choice("Calm the dog", 18, "animal handling", 12,
                "The dog sniffs you suspiciously, but lets you pass.",
                "The dog barks loudly, drawing the attention of... something in the dark.", 22, 21, 0, 0, null, null));
        node19.addChoice(new Choice("Force your way through", 18, "athletics", 10,
                "You drive the animal away, but its pained howl echoes unnaturally loud.",
                "You get bitten, and you hear a rustling sound from the alley...", 22, 21, 1, 0, null, null));
        nodes.add(node19);
        node19.setController(this.controller);

        StoryNode node20 = new StoryNode(20, "");
        node20.addChoice(new Choice("Continue on", 22));
        nodes.add(node20);
        node20.setController(this.controller);

        StoryNode node21 = new StoryNode(21,
                "A rustle in the darkness grows louder. You decide not to take risks and retreat, but you feel that someone is watching you.");
        node21.addChoice(new Choice("Return to the tavern", 14));
        node21.addChoice(new Choice("Continue on your path", 22));
        nodes.add(node21);
        node21.setController(this.controller);

        StoryNode node22 = new StoryNode(22,
                "You step onto a deserted street, where the only light is the pale glow of the moon breaking through the clouds. " +
                        "The doors of the houses are locked, the shutters closed. Even the wind seems to hold its breath, afraid to disturb the fragile balance of the night. " +
                        "Somewhere in the darkness, something clawed scrapes...\n\n" +
                        "You barely take twenty steps when a rat leaps out from under an overturned cart — but not an ordinary rat, it's the size of a large dog. " +
                        "Its fur is matted with dirt, its eyes glow yellow, and poisonous saliva drips from its mouth. It hisses and lunges at you!");
        node22.addChoice(new Choice("Attack", 23, "strength", 10, null, null, 23, 23, 0, 0, null, null));
        node22.addChoice(new Choice("Try to scare it away", 23, "persuasion", 8,
                "You scare the rat off, and it runs away, squealing pitifully.",
                "The rat does not respond to your attempts and bites you!", 24, 24, 2, 0, null, null));
        nodes.add(node22);
        node22.setController(this.controller);

        StoryNode node23 = new StoryNode(23,
                "You defeat the rat, but its bite burns like fire. Your leg buckles, and you fall into the mud, feeling the poison spreading through your body.\n\n" +
                        "Suddenly, the door bursts open, and a silhouette appears in the doorway.\n\n" +
                        "Aranka (hoarsely): \"Damn it! Quick, inside before the others smell the blood!\"");
        node23.addChoice(new Choice("Continue on your path", 24));
        nodes.add(node23);
        node23.setController(this.controller);


        StoryNode node24 = new StoryNode(24,
                "Aranka drags you into the tavern and quickly bandages your wounds with a salve that has a sharp smell.\n\n" +
                        "Aranka (sternly, while you regain consciousness): \"Are you out of your mind? Now is not the time to play hero!\"\n" +
                        "(She points to the locked shutters.)\n" +
                        "— Every night, worse things crawl out of the forest. Rats are only scouts. If you don't want to meet them — stay until morning.");
        node24.addChoice(new Choice("Agree and stay until morning", 48));
        node24.addChoice(new Choice("Insist on leaving", 25));
        nodes.add(node24);
        node24.setController(this.controller);

        StoryNode node25 = new StoryNode(25,
                "Aranka grabs you by the shoulder, her eyes burning with anxious fire: \"Then at least drink!\"\n\n" +
                        "You gulp down a thick tincture — the burning taste of wormwood and roots spreads down your throat, warming you inside.\n" +
                        "Aranka nods, releasing your hand, but her gaze holds a silent question: ‘Is the journey really more important than life?’\n" +
                        "After drinking the tincture, you continue your way to the gravedigger.\n" +
                        "The darkness beyond the tavern walls seems alive. Every rustle underfoot is like a whisper from beneath the earth. And when the wind quiets for a moment, you freeze: ahead, something moves in the bushes.\n" +
                        "A figure emerges from the shadows with pale skin and sharp fangs — a fight for life and death awaits!");
        node25.addChoice(new Choice("Attack", 25, "strength", 19, null, null, 27, 26, 0, 0, null, null));
        nodes.add(node25);
        node25.setController(this.controller);

        StoryNode node26 = new StoryNode(26,
                "You feel life leaving you... The last thing you see are her blue eyes, full of tears: 'Forgive me...'\n\n" +
                        "Silence. Only the crackling of ashes underfoot and the faint rustle of candles still smoldering in the locked room. No one heard your scream. No one came to help.\n\n" +
                        "Your body is found later...\n\n" +
                        "It lies where it all ended.\n" +
                        "Eyes open, frozen in fear.\n" +
                        "Skin paler than snow.\n" +
                        "Two neat, almost delicate wounds on your neck.\n\n" +
                        "You were completely drained of blood.\n\n" +
                        "Life goes on. But not for long.\n\n" +
                        "First — strange disappearances. Then — bodies found.\n" +
                        "And each new one worse than the last.\n\n" +
                        "They say someone returns at night. Quietly. Without a sound. Only the rustle of a dress and a cold stare.\n" +
                        "The village lives in fear again. And everyone fears that next night it will be their turn.\n\n" +
                        "\n\nGame over.");
        nodes.add(node26);
        node26.setController(this.controller);

        StoryNode node27 = new StoryNode(27,
                "You defeat the monster. She screams in pain, and her body burns in blue flames, leaving only ashes behind.\n\n");
        node27.addChoice(new Choice("Return to the tavern", 28, "persuasion", 15, null, null, 0, 0, 20, 0, null, null));
        nodes.add(node27);
        node27.setController(this.controller);

        StoryNode node28 = new StoryNode(28,
                "Gartes meets the hero in the tavern. He silently listens to your story, then hands over a heavy bag of gold: “Thank you, the village can breathe easy… I hope.”\n\n" +
                        "You receive 100 gold.");
        node28.addChoice(new Choice("End the adventure", 29, "persuasion", 0, null, null, 6, 7, 0, 100, null, null));
        nodes.add(node28);
        node28.setController(this.controller);

        StoryNode node29 = new StoryNode(29,
                "Your adventure in Filderville is over. The curse is lifted, but the shadow of the past still lingers in the air.\n\nGame over.");
        nodes.add(node29);
        node29.setController(this.controller);


        StoryNode node14 = new StoryNode(14,
                "You climb into the narrow attic room. The wind bangs the shutters, and cold drafts seep through cracks in the floor. " +
                        "Despite your fatigue, sleep won't come...\n\n" +
                        "Suddenly — a creak, then a muffled moan. Something is happening outside.");
        node14.addChoice(new Choice("Check what is happening", 30, "perception", 14,
                "You see a dark figure (human? monster?) dragging a limp body by the hair. Is that... Gartes?",
                "You only hear whispers and claws scraping on stones.", 31, 32, 0, 0, null, null));
        node14.addChoice(new Choice("Ignore it", 33));
        nodes.add(node14);
        node14.setController(this.controller);

        StoryNode node30 = new StoryNode(30, "");
        nodes.add(node30);
        node30.setController(this.controller);

        StoryNode node31 = new StoryNode(31,
                "You rush outside. The creature suddenly drops Gartes and disappears into the darkness.");
        node31.addChoice(new Choice("Chase the creature", 34, "acrobatics", 12,
                "You grab its hand — for a moment, you feel cold, almost dead skin and the suffocating scent of expensive perfume. " +
                        "The creature instantly breaks free and vanishes into the dark.\n\n" +
                        "Gartes lies unconscious. Deep, torn claw marks cover his neck. " +
                        "You pick him up and, spotting a faint light in a nearby house, run toward it.",
                "You stumble, hit your head (-2 HP), and lose consciousness.", 44, 35, 2, 0, null, null));
        nodes.add(node31);
        node31.setController(this.controller);

        StoryNode node34 = new StoryNode(34, "");
        nodes.add(node34);
        node34.setController(this.controller);

        StoryNode node32 = new StoryNode(32,
                "You only hear whispers and claws scraping against stone. Choosing not to risk it, you return to bed.");
        node32.addChoice(new Choice("Go back to sleep", 33));
        nodes.add(node32);
        node32.setController(this.controller);

        StoryNode node33 = new StoryNode(33,
                "You wake up late — the sun is already high in the sky. The tavern is empty, and Gartes is nowhere to be seen. " +
                        "You decide to go to the gravedigger to continue the investigation.");
        node33.addChoice(new Choice("Go to the gravedigger", 36));
        nodes.add(node33);
        node33.setController(this.controller);

        StoryNode node35 = new StoryNode(35,
                "You stumble, hit your head (-2 HP), and lose consciousness.\n\n" +
                        "You wake up in the morning and don't find Gartes — it seems the creature from last night dragged him away. You decide to visit the gravedigger.");
        node35.addChoice(new Choice("Go to the gravedigger", 36));
        nodes.add(node35);
        node35.setController(this.controller);

        StoryNode node36 = new StoryNode(36,
                "You reach the gravedigger's house — a low stone building with a door adorned with ancestral runes. " +
                        "On the doorstep stands a dwarf with a gray beard braided into knots and eyes as cold as stone. " +
                        "A woman next to him throws you a quick, evaluating glance before disappearing inside.\n\n" +
                        "Dwarf: \"Hey there, I'm Kirk. So you're the adventurer who agreed to take on this job? " +
                        "Gartes said you'd be poking your nose into dead matters. Come in, if you're not afraid of the smell.\"");
        node36.addChoice(new Choice("Enter the house", 37));
        nodes.add(node36);

        StoryNode node37 = new StoryNode(37,
                "You cross the threshold, and a wave of heavy, thick air envelops you.\n" +
                        "The smell hangs like a fog — decaying herbs, the bitter smoke of juniper, and beneath it all — a sweet, grave-like stickiness of balms, " +
                        "unable to mask the metallic tang of blood and old bones. " +
                        "It's as if death itself never left but merely hides in the corners, soaking into every stone.\n" +
                        "Kirk: \"Well, go ahead and ask,\" he rasps, scratching his beard. \"I'll tell you what I know…\"");
        node37.addChoice(new Choice("What can you tell me about the victims?", 38));
        nodes.add(node37);

        StoryNode node38 = new StoryNode(38,
                "Kirk: \"Stuff you wouldn't say in front of kids. They were all sick or old. This one here… (points to a hatch in the floor) " +
                        "Let his gangrene get so bad you could cut his leg off with an axe. And then — the clay. Every time — the same one.\"");
        node38.addChoice(new Choice("Where did the clay come from?", 39));
        node38.addChoice(new Choice("Why are there no wounds on the bodies?", 40));
        nodes.add(node38);

        StoryNode node39 = new StoryNode(39,
                "Kirk: \"That same clay was bought by old man Brooks — for fixing up the family crypt. " +
                        "After the fire, the bags were left in the shed. And now... (lowers his voice) — It's on every victim. " +
                        "As if they were dragged through it.\"");
        node39.addChoice(new Choice("Why are there no wounds on the bodies?", 40));
        nodes.add(node39);

// Examining the body
        StoryNode node40 = new StoryNode(40,
                "Kirk: \"Who said there were no wounds? Go down — you'll see.\"\n\n" +
                        "Kirk leads you to the basement, where a man's body lies on a stone table. " +
                        "The air is filled with the smell of herbs and salt — an attempt to slow decomposition.\n\n" +
                        "Kirk (dryly): \"See for yourself. But just once. The dead don’t like being disturbed.\"");
        node40.addChoice(new Choice("Examine the body", 40, "investigation", 7,
                "You notice drag marks on the back (as if the body was pulled along the ground), numerous small scratches (similar to claw marks), and a decaying left leg (stage 4 gangrene).\n\n" +
                        "Kirk: \"Poor guy could barely walk. Who would’ve dragged him into the woods?\"",
                "You only see clay and general emaciation.\n\n" +
                        "Kirk: \"That's enough poking around! Go to the shed if you're that eager.\"", 42, 43, 0, 0, null, null));
        nodes.add(node40);
        node40.setController(this.controller);


        StoryNode node42 = new StoryNode(42,
                "You reflect on what you've seen. It seems the next destination is the Brooks’ shed.");
        node42.addChoice(new Choice("Head to the Brooks’ shed", 49));
        nodes.add(node42);
        node42.setController(this.controller);

        StoryNode node43 = new StoryNode(43,
                "You decide to head to the Brooks’ shed to investigate on your own.");
        node43.addChoice(new Choice("Head to the Brooks’ shed", 49));
        nodes.add(node43);
        node43.setController(this.controller);

        StoryNode node44 = new StoryNode(44,
                "A woman with piercing green eyes and disheveled hair greets you at the threshold, framed by the glow of a burning hearth.\n" +
                        "\"Quick, get in! Before it comes back!\"\n" +
                        "You rush inside. The air is thick with the scent of dried herbs. Bundles of wormwood, string dreamcatchers, strange dolls, and bone-and-branch amulets hang everywhere.\n" +
                        "\"Again, huh?\" the woman frowns. \"Put him down over here.\"\n" +
                        "You gently lay Gartes on a rough wooden bed. She quickly inspects him, muttering under her breath and applying a salve that lets off a faint smoke.\n" +
                        "\"Let's skip the chatter. I'm Aranka. Herbalist. Now stay out of the way. Sit still while I patch this fool up.\"\n" +
                        "She stops the bleeding, rubs the wounds with tinctures. After a few minutes, Gartes groans faintly and opens his eyes.\n" +
                        "\"D-Don’t go out at night... There... it...\"\n" +
                        "\"Hush,\" Aranka cuts him off, pushing him back onto the pillow. \"Lie still. Don’t move. Try listening to a woman for once.\"\n" +
                        "She turns to you:\n" +
                        "\"And you — come here. I need to check if it got you.\"\n" +
                        "You step closer, letting her examine your body. Her cold fingers trace your arms and neck.\n" +
                        "\"Hmm. Lucky one. Not a single scratch. Well, if you’re in one piece — ask your questions. We’ve got time until dawn.\"");
        node44.addChoice(new Choice("Ask about the creature", 45));
        node44.addChoice(new Choice("Ask about the victims", 46));
        node44.addChoice(new Choice("Ask about the perfume", 47));
        node44.addChoice(new Choice("Stay with Aranka until morning", 48));
        node44.addChoice(new Choice("Go to the gravedigger", 25));
        nodes.add(node44);

        StoryNode node45 = new StoryNode(45,
                "Aranka: \"It showed up after the fire in the Brooks mansion. But it’s not a ghost... or not just a ghost.\"");
        node45.addChoice(new Choice("Ask about the victims", 46));
        node45.addChoice(new Choice("Ask about the perfume", 47));
        node45.addChoice(new Choice("Stay with Aranka until morning", 48));
        node45.addChoice(new Choice("Go to the gravedigger", 25));
        nodes.add(node45);

        StoryNode node46 = new StoryNode(46,
                "Aranka: \"They looked like they dried up from the inside. The gravedigger saw more — ask him.\"");
        node46.addChoice(new Choice("Ask about the creature", 45));
        node46.addChoice(new Choice("Ask about the perfume", 47));
        node46.addChoice(new Choice("Stay with Aranka until morning", 48));
        node46.addChoice(new Choice("Go to the gravedigger", 25));
        nodes.add(node46);

        StoryNode node47 = new StoryNode(47,
                "Aranka: \"Black Rose perfume... Only noble ladies wore that. Odd, isn’t it?\"");
        node47.addChoice(new Choice("Ask about the creature", 45));
        node47.addChoice(new Choice("Ask about the victims", 46));
        node47.addChoice(new Choice("Stay with Aranka until morning", 48));
        node47.addChoice(new Choice("Go to the gravedigger", 25));
        nodes.add(node47);

        StoryNode node48 = new StoryNode(48,
                "You decide to stay with Aranka until morning. The night passes quietly, and you head to the gravedigger.");
        node48.addChoice(new Choice("Go to the gravedigger", 36));
        nodes.add(node48);

        StoryNode node49 = new StoryNode(49,
                "You approach the shed near the Brooks mansion. It once stored construction materials, " +
                        "but now it looks pitiful and forgotten. The gates are broken, the roof sagging, and the walls overgrown with thorny burrs. " +
                        "You step inside. Boards, rusty iron, and bags of dried clay crunch underfoot. " +
                        "In the corner lies a broken cart, and on the shelves — empty bottles and rotten ropes.");
        node49.addChoice(new Choice("Search the shed", 49, "investigation", 10,
                "Amid the clutter, you notice part of the floor has sagged under something heavy. Looking closer, you see drag marks — " +
                        "as if something was pulled from here toward the mansion. The tracks lead to a tall fence and vanish at the gate.",
                "You rummage through piles of junk but find nothing suspicious — just a couple of rat nests and an old rusty nail.",
                51, 52, 0, 0, null, null));
        nodes.add(node49);
        node49.setController(this.controller);

        StoryNode node51 = new StoryNode(51, "");
        node51.addChoice(new Choice("Leave the shed", 53));
        nodes.add(node51);
        node51.setController(this.controller);


        StoryNode node52 = new StoryNode(52, "");
        node52.addChoice(new Choice("Leave the shed", 53));
        nodes.add(node52);
        node52.setController(this.controller);

        StoryNode node53 = new StoryNode(53,
                "You step out of the shed and suddenly hear a rustle in the bushes. A boy of about ten jumps out from around the corner, with mischievous eyes and a shirt stained with mud.\n\n" +
                        "Shket: \"Hey! Who are you? What are you snooping around for? This is my turf!\"");
        node53.addChoice(new Choice("I'm just looking around. And who are you?", 54));
        node53.addChoice(new Choice("Ignore him and walk away", 56));
        nodes.add(node53);

        StoryNode node54 = new StoryNode(54,
                "Shket: \"I’m Shket! Fastest in the village! I bet the boys I could run to the Brooks’ gate and touch it. They’re scared, but I’m not!\"\n\n");
        node54.addChoice(new Choice("Why are they scared?", 55));
        nodes.add(node54);

        StoryNode node55 = new StoryNode(55,
                "Shket (lowering his voice): \"What, you don’t know? There are ghosts! They howl and moan at night, and... (he glances around)\n" +
                        "\"They say people go missing. The village elder wanted to check, but young Brooks won’t give him the key. Sits in his house like a rat in a hole, and lets no one in.\n" +
                        "\"Before you can say anything, Shket flinches at a distant scream and runs off, leaving you alone with grim thoughts.\"");
        node55.addChoice(new Choice("Continue on your way", 56));
        nodes.add(node55);

        StoryNode node56 = new StoryNode(56,
                "Now you have a choice: go to Brooks Jr.'s house first or find a way to sneak into the manor.");
        node56.addChoice(new Choice("Go to Brooks Jr.'s house", 57));
        node56.addChoice(new Choice("Try to enter the manor without a key", 62));
        nodes.add(node56);

        StoryNode node57 = new StoryNode(57,
                "Brooks Jr.'s house looks more like a fortress: the windows are covered with massive shutters, and the door is iron with a heavy bolt. " +
                        "You knock. Slow footsteps are heard, a click of the bolt, and the door opens slightly on a chain. Through the gap, you see a gaunt man’s face with dark circles under his eyes.\n\n" +
                        "Brooks Jr.: \"Who is it this time? If you're from the village — go away. I've had enough of your nonsense.\"\n\n" +
                        "You: \"Good afternoon. My name is " + player.getName() + ". I'm investigating the strange events happening around here.\"\n\n" +
                        "Brooks Jr.: \"" + player.getName() + ", you say? And what do you want from me?\"");
        node57.addChoice(new Choice("I need the key to the Brooks Manor.", 58, "persuasion", 12,
                "Brooks Jr.: \"You... You don’t understand what you’re getting into.\" (His eyes dart around.) \"Here! Just don’t say I didn’t warn you!\"",
                "Brooks Jr.: \"I don’t have any keys! Get out. While you still can.\"", 59, 60, 0, 0, "Manor Key", null));
        node57.addChoice(new Choice("People are disappearing. I beg you — please help.", 58, "deception", 14,
                "Brooks Jr.: \"You... You really want to help? Then take it.\" (He hands over the key.) \"But if you hear whispering in the attic — run. Don’t look back.\"",
                "Brooks Jr.: \"Help? No one can help anymore.\"", 59, 60, 0, 0, "Manor Key", null));
        nodes.add(node57);
        node57.setController(this.controller);

        StoryNode node58 = new StoryNode(58, "");
        nodes.add(node58);
        node58.setController(this.controller);

        StoryNode node59 = new StoryNode(59,
                "Brooks Jr. hands you the key to the manor. You sense he wants to say something else but remains silent.");
        node59.addChoice(new Choice("Go to the manor", 61));
        nodes.add(node59);
        node59.setController(this.controller);

        StoryNode node60 = new StoryNode(60,
                "Brooks Jr. slams the door shut. Looks like you’ll have to find another way into the manor.");
        node60.addChoice(new Choice("Try to enter the manor without a key", 66));
        nodes.add(node60);
        node60.setController(this.controller);

        StoryNode node61 = new StoryNode(61,
                "The massive lock on the gate creaks but yields. The gate opens with a heavy groan, as if reluctant to let you in.");
        node61.addChoice(new Choice("Enter the manor", 50));
        nodes.add(node61);
        node61.setController(this.controller);

        StoryNode node62 = new StoryNode(62,
                "You stand before the tall stone wall surrounding the Brooks manor. The three-meter-high walls, topped with sharp iron spikes, " +
                        "leave no doubt — the owners weren’t expecting guests. The gate is massive, oak, with wrought-iron bolts and a padlock.");
        node62.addChoice(new Choice("Try to climb over the wall", 63, "acrobatics", 15,
                "You manage to find a few rough spots in the stones and, risking injury from the spikes, climb over the wall and land in the overgrown bushes.",
                "Halfway up, a stone under your foot crumbles, and you fall, bruising yourself (-1 HP).", 65, 64, 1, 0, null, null));
        node62.addChoice(new Choice("Search the estate perimeter for a weak spot", 63, "perception", 8,
                "Under a layer of leaves, you discover a half-covered underground passage — likely an old water drain. It's narrow, but you can squeeze through.",
                "Nothing found. You'll have to look for another way.", 65, 64, 0, 0, null, null));
        node62.addChoice(new Choice("Try to pick the lock on the gate", 63, "sleight of hand", 12,
                "Through gritted teeth, you pray to all the gods as the thin metal slides inside the mechanism. Click! The lock gives way.",
                "The lock won’t budge, and your attempts only attract attention — somewhere in the yard, a dog starts barking.", 65, 64, 0, 0, null, null));
        node62.addChoice(new Choice("Go to Brooks Jr.'s house", 56));
        nodes.add(node62);
        node62.setController(this.controller);

        StoryNode node63 = new StoryNode(63, "");
        nodes.add(node63);
        node63.setController(this.controller);

        StoryNode node64 = new StoryNode(64,
                "Your attempts to get into the manor have failed. You’ll have to try something else.");
        node64.addChoice(new Choice("Return to choices", 62));
        nodes.add(node64);
        node64.setController(this.controller);

        StoryNode node65 = new StoryNode(65,
                "You find yourself on the abandoned grounds of the manor. The tall stone wall you climbed over now cuts off any chance of retreat.\n" +
                        "Before you stands a two-story mansion with a steep roof and a massive attic window that looks like a blind eye.\n" +
                        "The once-grand facade is now crumbling, with peeling plaster revealing cracked masonry.\n" +
                        "The ground floor windows are boarded up with thick planks, as if someone tried to lock something inside.");
        node65.addChoice(new Choice("Enter the manor", 66));
        nodes.add(node65);

        StoryNode node66 = new StoryNode(66,
                "You stand in the spacious hall of what was once a luxurious manor. The air reeks of soot and dust. " +
                        "Two armored knights stand frozen on either side of the entrance, like silent guardians. A wooden staircase leading up is partially collapsed. " +
                        "In the dim light, you spot a door beneath the stairs — it leads to the basement. Portraits of the Brooks family hang on the walls.");
        node66.addChoice(new Choice("Inspect the portraits", 67));
        node66.addChoice(new Choice("Try to open the basement door", 68, "athletics", 13,
                "You strain — and the door creaks open.",
                "You push with all your might, but the door won't budge.", 69, 66, 0, 0, null, null));
        node66.addChoice(new Choice("Try to turn on the lights", 70, "perception", 10,
                "You pull the first lever — a click is heard upstairs, but no lights turn on. The second lever — and bright light floods from the ceiling!",
                "You pull the first lever — a deafening pop echoes! Something exploded upstairs. The second lever still turns on the lights, but the hall feels more dangerous now.",
                66, 66, 0, 0, null, null));
        node66.addChoice(new Choice("Enter the dining room", 72));
        node66.addChoice(new Choice("Enter the Brooks' bedroom", 75));
        node66.addChoice(new Choice("Enter Olivia's bedroom", 73));
        node66.addChoice(new Choice("Go to the second floor", 86));
        nodes.add(node66);
        node66.setController(this.controller);

        StoryNode node67 = new StoryNode(67,
                "The largest portrait depicts three people: a middle-aged man with a piercing gaze, a woman with gentle features, and a boy — " +
                        "but his face has been crudely scratched out with something sharp. Below it is another painting: the man appears older now, likely the same person, " +
                        "standing next to a new woman and a young girl. Her eyes, like her mother's, are bright blue. The man's eyes are dark.\n" +
                        "The captions read: Anthony Jr., Livanda, and Olivia.\n" +
                        "You notice that in every image where Anthony Jr. appears, his face is either scratched out or painted over.\n" +
                        "The women’s eyes are a cold blue, while Brooks’s are deep and dark, almost bottomless.");
        node67.addChoice(new Choice("Return to the hall", 66));
        nodes.add(node67);
        node67.setController(this.controller);

        StoryNode node68 = new StoryNode(68, "");
        nodes.add(node68);
        node68.setController(this.controller);

        StoryNode node69 = new StoryNode(69,
                "Descending the stairs, you find yourself in a damp, dark space. The air smells of mold and something rancid. " +
                        "Ahead lie two rooms: one is a utility room with pipes and levers, the other a former wine cellar. " +
                        "In the darkness, you hear a faint rustling — something crawling among the shattered barrels.");
        node69.addChoice(new Choice("Inspect the wine cellar", 71, "survival", 8,
                "You notice a note on the wall: 'The Brooks’ private wine collection.' The barrels have been recently smashed — as if someone destroyed them on purpose.",
                "Bugs bite you (-2 HP), the stench makes you sick, and you retreat from the basement.", 66, 66, 2, 0, null, null));
        nodes.add(node69);
        node69.setController(this.controller);

        StoryNode node71 = new StoryNode(71, "");
        nodes.add(node71);
        node71.setController(this.controller);

        StoryNode node70 = new StoryNode(70, "");
        node70.addChoice(new Choice("Return to the hall", 66));
        nodes.add(node70);
        node70.setController(this.controller);

        StoryNode node72 = new StoryNode(72,
                "The dining room looks like a fight broke out here. The table is tilted, chairs are scattered, and in the center — a kitchen knife stabbed into the wood. " +
                        "The word 'HATE!' is carved into the tabletop. The air reeks of rot — leftovers abandoned long ago.");
        node72.addChoice(new Choice("Inspect the dining room", 73));
        node72.addChoice(new Choice("Inspect the knife", 74));
        node72.addChoice(new Choice("Return to the hall", 66));
        nodes.add(node72);

        StoryNode node73 = new StoryNode(73,
                "In one of the pots, you find a small key. It might unlock something.");
        node73.addChoice(new Choice("Take the key", 72, null, 0, null, null, 72, 72, 0, 0, "Key", null));
        nodes.add(node73);
        node73.setController(this.controller);

        StoryNode node74 = new StoryNode(74,
                "The blade is stained with rust. You're certain it's blood.");
        node74.addChoice(new Choice("Return to the dining room", 72));
        nodes.add(node74);
        node74.setController(this.controller);

        StoryNode node75 = new StoryNode(75,
                "The room feels frozen in time. The scent of perfume lingers, the large bed is unmade, and a fallen portrait again shows Anthony’s face scratched out. " +
                        "You hear rustling from the wardrobe...");
        node75.addChoice(new Choice("Open the drawer", 76));
        node75.addChoice(new Choice("Open the wardrobe", 77));
        node75.addChoice(new Choice("Return to the hall", 66));
        nodes.add(node75);

        StoryNode node76 = new StoryNode(76,
                "You find a torn note: \"... I managed to hide them again using riverstone powder, but it seems Olivia is starting to suspect. " +
                        "I saw her gaze... there was sympathy in it...\"");
        node76.addChoice(new Choice("Return to the bedroom", 63));
        nodes.add(node76);

        StoryNode node77 = new StoryNode(77,
                "A giant rat leaps out of the wardrobe and attacks you!");
        node77.addChoice(new Choice("Attack", 78, "strength", 10, null, null, 78, 78, 2, 0, null, null));
        nodes.add(node77);
        node77.setController(this.controller);

        StoryNode node78 = new StoryNode(78,
                "You defeat the rat, but its bite burns like fire.");
        node78.addChoice(new Choice("Return to the hall", 66));
        nodes.add(node78);
        node78.setController(this.controller);


        StoryNode node79 = new StoryNode(79,
                "Olivia's bedroom door is locked. You need a key or lockpicking skill.");
        node79.addChoice(new Choice("Use the key", 80, null, 0, null, null, 80, 80, 0, 0, null, "Key"));
        node79.addChoice(new Choice("Pick the lock", 80, "sleight of hand", 10,
                "The lock clicks open.",
                "The lock won't budge.", 80, 66, 0, 0, null, null));
        node79.addChoice(new Choice("Return to the hall", 66));
        nodes.add(node79);
        node79.setController(this.controller);

        StoryNode node80 = new StoryNode(80,
                "A young girl's room. A broken mirror, scattered belongings, blood everywhere. " +
                        "On the floor lies a portrait labeled 'Olivia Brooks'. " +
                        "There are handwritten pages scattered around.");
        node80.addChoice(new Choice("Read the diary", 81));
        node80.addChoice(new Choice("Ignore it", 82));
        nodes.add(node80);
        node80.setController(this.controller);

        StoryNode node81 = new StoryNode(81,
                "You read a diary page:\n\n" +
                        "\"...I hate him! I hate him! How could he do this to me!? What kind of father is capable of such things… to his own daughter? " +
                        "It would have been better if he had just left me! Never touched me! I hate him!\"\n\n" +
                        "Another note:\n\n" +
                        "\"He won’t let me send a letter to mom. I think he’s starting to suspect something. But this time I followed him and saw the code to his study: 478942. " +
                        "When he falls asleep, I’ll do it myself. I must, even if I'm scared… I'm so scared.\"");
        node81.addChoice(new Choice("Keep exploring", 82));
        nodes.add(node81);

        StoryNode node82 = new StoryNode(82,
                "As you leave the room — a loud metallic sound. One of the knights has disappeared...");
        node82.addChoice(new Choice("Enter Anton’s study", 83));
        nodes.add(node82);

        StoryNode node83 = new StoryNode(83,
                "You approach a door with a code lock.");
        node83.addChoice(new Choice("Enter code 478942", 84));
        node83.addChoice(new Choice("Return to the hall", 66));
        nodes.add(node83);

        StoryNode node84 = new StoryNode(84,
                "The study reeks of alcohol and something musty. On the wall — a large portrait of Anton Sr., as if watching you. " +
                        "On the desk — a battered book with torn-out pages.");
        node84.addChoice(new Choice("Inspect the desk", 85));
        nodes.add(node84);

        StoryNode node85 = new StoryNode(85,
                "On the desk — a diary. Most pages are torn out. The remaining ones are written in a woman’s hand:\n\n" +
                        "\"Testimonies of Anton Brooks Jr.’s crimes. I, Gloria Brooks, plead for my husband to be judged and for protection for me and my daughter…\"\n" +
                        "\"…he started drinking, beating me. One day he… said he would throw Olivia into the forest to feed the wolves…\"\n" +
                        "\"Olivia dreams of becoming a healer…\"\n" +
                        "\"…I’m afraid. We need help. Tomorrow a messenger will arrive. I’ll give him these records…\"\n\n" +
                        "The last note, in a different handwriting:\n" +
                        "— \"I hate… I hate him!\"");
        node85.addChoice(new Choice("Return to the hall", 66));
        nodes.add(node85);


        StoryNode node86 = new StoryNode(86,
                "You carefully ascend the creaky stairs to the second floor. The floorboards bend beneath your feet. " +
                        "The smell of burning hangs in the air. The rooms are empty, walls charred, but some areas have fresh boards — someone tried to start repairs. " +
                        "In the corner lies a man. His face is bruised and covered in soot. He breathes heavily, muttering: \"The... Brooks... are cursed...\"\n\n" +
                        "His eyes roll back and he loses consciousness. You hear a woman’s sobbing from the end of the floor. " +
                        "At the end of the corridor — a massive iron door. The lock is old but functional.");
        node86.addChoice(new Choice("Open the door", 87, "sleight of hand", 12,
                "The lock clicks, and the door opens.",
                "You lose your balance, fall through rotten floorboards and crash to the first floor (-2 HP).", 88, 66, 2, 0, null, null));
        nodes.add(node86);
        node86.setController(this.controller);

        StoryNode node87 = new StoryNode(87, "");
        nodes.add(node87);
        node87.setController(this.controller);

        StoryNode node88 = new StoryNode(88,
                "A windowless room. Many lit candles, their flames unnaturally still. They cannot be extinguished. " +
                        "In the center — a red circle with strange runes. On a platform lies a mummified finger, surrounded by magic.");
        node88.addChoice(new Choice("Examine the books", 89, "arcana", 10,
                "You realize this is a collection of metamorphosis rituals, changes of form... and possibly life. The necromantic nature of the spells is disturbing.",
                "You do not understand what is written in the books.", 90, 90, 0, 0, null, null));
        node88.addChoice(new Choice("Go up to the attic", 90));
        nodes.add(node88);
        node88.setController(this.controller);

        StoryNode node89 = new StoryNode(89, "");
        nodes.add(node89);
        node89.setController(this.controller);

        StoryNode node90 = new StoryNode(90,
                "You climb up to the attic. It’s a small room under a triangular roof, with one window shuttered. " +
                        "It smells of dampness, wax, and... blood. In the corner sits a girl. Her dress is in tatters, stained with blood. She is sobbing.\n\n" +
                        "The girl turns around. Her face is gentle, but her eyes glow with a dead blue light.\n\n" +
                        "Olivia: \"You... came? I didn’t think anyone would come up here. It’s dangerous... but I guess I don’t care anymore. You don’t know who I am, do you?\"\n\n" +
                        "You: \"Who are you?\"\n\n" +
                        "Olivia: \"I am Olivia Brooks. Or what’s left of her. I knew everything... everything. Father... he... he was a monster. " +
                        "I was scared, but I watched. Mother tried to pass the diary... she wanted to save us. But she didn’t make it. He caught her... " +
                        "He locked her up, beat her, tortured her... I couldn’t endure it anymore. I snuck into his office... found the diary... then he caught me. " +
                        "Drunk, wild, with a bottle... I told him everything. He hit me. I tried to run, but he was faster. " +
                        "I bit him — tried to break free... He threw a bottle at me... and... flames... everything on fire... " +
                        "I died. Or I was supposed to. But he... he brought me back. At some cost. He sacrificed mother. Cut off his finger. " +
                        "And all to bring me back... But I am no longer human.\"");
        node90.addChoice(new Choice("Agree to help", 91));
        node90.addChoice(new Choice("Attack", 92));
        nodes.add(node90);
        node90.setController(this.controller);

        StoryNode node91 = new StoryNode(91,
                "Olivia weakly smiles: \"Thank you... The dagger should be with him. He always carries it.\"");
        node91.addChoice(new Choice("Go to Anton Brooks", 93));
        nodes.add(node91);
        node91.setController(this.controller);

        StoryNode node92 = new StoryNode(92,
                "Olivia stands up, her eyes flare brighter. She doesn’t want to fight, but defends herself!");
        node92.addChoice(new Choice("Attack", 84, "strength", 18, null, null, 27, 26, 0, 0, null, null));
        nodes.add(node92);
        node92.setController(this.controller);

        StoryNode node93 = new StoryNode(93,
                "You head to Anton Brooks’ new house at the edge of the forest. Darkness and despair fill the house. " +
                        "In the corner of the office sits Brooks himself. He turns sharply, raising a shotgun... Click. Misfire.\n\n" +
                        "He looks at you with empty eyes: \"So, the end has come...\"\n\n" +
                        "He nods toward a hidden drawer. Inside is a dagger: curved, with a handle wrapped in dark cloth. It burns cold to the touch.");
        node93.addChoice(new Choice("Take the dagger and return to the mansion", 94, null, 0, null, null, 94, 94, 0, 0, "Ritual Dagger", null));
        nodes.add(node93);
        node93.setController(this.controller);

        StoryNode node94 = new StoryNode(94,
                "With the dagger you return to the mansion and climb to the second floor. The room feels frozen in time. " +
                        "In the center — an altar with a blackened finger surrounded by a circle of bloody runes.\n\n" +
                        "You step forward. The runes flare. The air trembles. You plunge the dagger into the flesh.\n\n" +
                        "The world freezes. The runes fade. Silence.\n\n" +
                        "A scream in the distance. Not of pain, but of freedom.\n\n" +
                        "Olivia appears in the doorway. Brooks recoils in horror: \"Daughter... I... I loved you...\"\n\n" +
                        "She looks at him with contempt: \"Live. Suffer. Like mother and I did.\" — and vanishes into the night.");
        node94.addChoice(new Choice("Return to the tavern", 28));
        nodes.add(node94);
        node94.setController(this.controller);

    }

    // Получение текущего узла
    public StoryNode getCurrentNode() {
        return nodes.stream().filter(n -> n.getId() == currentNodeId).findFirst().orElse(null);
    }

    // Проверка наличия предмета
    public boolean hasItem(String item) {
        return inventory.getOrDefault(item, false);
    }


    // Выбор действия
    public String makeChoice(int choiceIndex) {
        StoryNode currentNode = getCurrentNode();
        if (currentNode == null || choiceIndex < 0 || choiceIndex >= currentNode.getChoices().size()) {
            return "Wrong choice.";
        }

        Choice choice = currentNode.getChoices().get(choiceIndex);
        if (choice.getItemRequired() != null && !hasItem(choice.getItemRequired())) {
            return "You don't have the required item:" + choice.getItemRequired() + ".";
        }

        StringBuilder result = new StringBuilder();

        if (choice.getSkill() != null) {
            boolean success = player.makeSkillCheck(choice.getSkill(), choice.getDc());
            result.append(success ? choice.getSuccessOutcome() : choice.getFailureOutcome()).append("\n\n");
            currentNodeId = success ? choice.getSuccessNodeId() : choice.getFailureNodeId();
            if (choice.getHpLoss() > 0 && !success) {
                player.takeDamage(choice.getHpLoss());
                result.append("You're losing").append(choice.getHpLoss()).append(" HP.\n");
            }
            if (choice.getGoldChange() != 0) {
                gold += choice.getGoldChange();
                result.append("You're getting").append(choice.getGoldChange()).append(" golden.\n");
            }
            if (choice.getItemAdd() != null) {
                inventory.put(choice.getItemAdd(), true);
                result.append("You get the item:").append(choice.getItemAdd()).append(".\n");
            }
        } else {
            currentNodeId = choice.getNextNodeId();
            if (choice.getItemAdd() != null) {
                inventory.put(choice.getItemAdd(), true);
                result.append("You get the item:").append(choice.getItemAdd()).append(".\n");
            }
        }

        StoryNode nextNode = getCurrentNode();
        if (nextNode != null && !nextNode.getDescription().isEmpty()) {
            result.append("\n").append(nextNode.getDescription());
        }

        return result.toString();
    }

    // Бой с противником
    private String fightEnemy(Enemy enemy) {
        StringBuilder result = new StringBuilder();
        while (enemy.isAlive() && player.isAlive()) {
            // Ход игрока
            if (player.attemptToHit(enemy.getArmorClass())) {
                int damage = player.dealDamage(player.getAbilities().get(0).getName());
                enemy.takeDamage(damage);
                result.append("You're hitting the").append(enemy.getName()).append("and apply").append(damage).append(" damage.\n");
            } else {
                result.append("You miss the target of").append(enemy.getName()).append(".\n");
            }

            // Ход врага, если жив
            if (enemy.isAlive()) {
                if (player.attemptToHit(player.getArmorClass())) {
                    int damage = rollDice(enemy.getAttackDice());
                    player.takeDamage(damage);
                    result.append(enemy.getName()).append("will attack you, inflicting").append(damage).append("  damage.\n");
                } else {
                    result.append(enemy.getName()).append("misses.\n");
                }
            }
        }

        if (enemy.isAlive()) {
            result.append("You're defeated").append(enemy.getName()).append(".\n");
        } else {
            result.append("You're win").append(enemy.getName()).append("!\n");
        }

        return result.toString();
    }

    // Бросок кубика
    private int rollDice(String dice) {
        String[] parts = dice.split("d");
        int count = Integer.parseInt(parts[0]);
        int sides = Integer.parseInt(parts[1]);
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (int) (Math.random() * sides) + 1;
        }
        return total;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getGold() {
        return gold;
    }

    public Map<String, Boolean> getInventory() {
        return new HashMap<>(inventory);
    }
}