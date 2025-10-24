package gamecharacters;


import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.Direction;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;
//import gameobjects.NinjaObjectType;

import java.awt.image.BufferedImage;
import java.util.LinkedList;
// work on take damge method
// talk to the player team
// we are using hitboxes
//
 // what is the boss going to interact with the player and the ground.




public class LevelBoss extends GameCharacter {
    private int attackCooldown = 0; // frames until next attack allowed
    private int attackPhase = 1;// 1 = normal, 2 = enraged, etc.
    private Animation attack;
    private int frameCounter = 0;   // used for movement timing


    public LevelBoss(String name,
                     int x, int y, int z,
                     int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.LEVEL_BOSS,
                x, y, scaleWidth, scaleHeight);

    }

    @Override
    public void initializeStatus() {
        // The boss should be stronger and slower than regular enemies
        speed = 2;                 // slower but powerful
        setTotalHealth(1000);      // high HP for a boss
        setCurHealth(1000);
        //attackPower = 50;          // you can define this field in GameCharacter if needed
        curAnimation = idle;       // start idle
    }

    @Override
    public void initializeAnimations() {

// Idle animation // idel is 0
        BufferedImage idleImg = GameThread.resourceManager.loadImageResource("spritesheets/bossidle.png", "");
        idle = new Animation(idleImg, "boss_idle", scaleWidth, scaleHeight);
// Walk right animation (temporarily we can reuse attack sprite if needed)
// walking right is 3
        Spritesheet walkRightSheet = new Spritesheet("boss_walking/boss_walking_3.png", 1, 1, 1, false);
        walkRight = new Animation(walkRightSheet, scaleWidth, scaleHeight);
        walkRight.setSpeed(5);
        runRight = walkRight;
// Walk left animation
// walking left is 2
        Spritesheet walkLeftSheet = new Spritesheet("boss_walking/boss_walking_2.png", 1, 1, 1, false);
        walkLeft = new Animation(walkLeftSheet, scaleWidth, scaleHeight);
        walkLeft.setSpeed(5);
        runLeft = walkLeft;

// Attack animations
        // ====== BASIC ATTACKS ======
        Spritesheet attackRightSheet = new Spritesheet(
                "boss_attack/boss_attack_right.png", 3, 1, 3);
        attackRight = new Animation(attackRightSheet, (int)(scaleWidth * 1.2), scaleHeight);
        attackRight.setSpeed(4);

        Spritesheet attackLeftSheet = new Spritesheet(
                "boss_attack/boss_attack_left.png", 3, 1, 3, false);
        attackLeft = new Animation(attackLeftSheet, (int)(scaleWidth * 1.2), scaleHeight);
        attackLeft.setSpeed(4);

// ====== HEAVY ATTACK (Phase 2) ======
        // You can reuse same sprite temporarily if needed.
        // we need the engine to support them
        Spritesheet heavyRightSheet = new Spritesheet(
                "boss_attack/boss_heavy_right.png", 3, 1, 3);
        Animation heavyAttackRight = new Animation(heavyRightSheet, (int)(scaleWidth * 1.3), scaleHeight);
        heavyAttackRight.setSpeed(3);

        Spritesheet heavyLeftSheet = new Spritesheet(
                "boss_attack/boss_heavy_left.png", 3, 1, 3, false);
        Animation heavyAttackLeft = new Animation(heavyLeftSheet, (int)(scaleWidth * 1.3), scaleHeight);
        heavyAttackLeft.setSpeed(3);


        // ====== SPECIAL ATTACK (Phase 3) ======
        Spritesheet specialRightSheet = new Spritesheet(
                "boss_attack/boss_special_right.png", 4, 1, 4);
        Animation specialAttackRight = new Animation(specialRightSheet, (int)(scaleWidth * 1.4), scaleHeight);
        specialAttackRight.setSpeed(2);

        Spritesheet specialLeftSheet = new Spritesheet(
                "boss_attack/boss_special_left.png", 4, 1, 4, false);
        Animation specialAttackLeft = new Animation(specialLeftSheet, (int)(scaleWidth * 1.4), scaleHeight);
        specialAttackLeft.setSpeed(2);

        // ====== DIE (Death animation) ======
        Spritesheet dieRightSheet = new Spritesheet(
                "boss_die/boss_die_right.png", 4, 1, 4);
        dieRight = new Animation(dieRightSheet, scaleWidth, scaleHeight);
        dieRight.setSpeed(3);

        Spritesheet dieLeftSheet = new Spritesheet(
                "boss_die/boss_die_left.png", 4, 1, 4, false);
        dieLeft = new Animation(dieLeftSheet, scaleWidth, scaleHeight);
        dieLeft.setSpeed(3);

    }

// work on the direction
    public void update(LinkedList<GameObject> objects) {

        super.update((GameObjects) objects);

        // Example: follow player X position (you can pass player reference later)
        // For now, let's make it move left/right randomly for testing
        int randomNumber = (int) (Math.random() * 100);

        if (randomNumber < 40) {
            velX = speed;
            curAnimation = walkRight;
        } else if (randomNumber < 80) {
            velX = -speed;
            curAnimation = walkLeft;
        } else {
            velX = 0;
            curAnimation = idle;
            performAttack();
        }

        // Countdown for attack cooldown
        if (attackCooldown > 0) attackCooldown--;
    }
// this would be called when it hits a player
    public void takeDamage(int damage) {
        setCurHealth(getCurHealth() - damage);

        // Optional: play a hurt animation
        System.out.println(getName() + " took " + damage + " damage! Health now: " + getCurHealth());

        if (getCurHealth() <= 0) {
            getDieRightAnimation();
        }
    }







    // =============================
    // Attack logic by phase
    // =============================
    private void performAttack() {
        if (attackCooldown > 0) return;

        double healthPercent = (double) getCurHealth() / getTotalHealth();
        if (healthPercent > 0.6) {
            attackPhase = 1;
        } else if (healthPercent > 0.3) {
            attackPhase = 2;
        } else {
            attackPhase = 3;
        }

        switch (attackPhase) {
            case 1:
                if (Math.random() < 0.3) basicAttack();
                break;
            case 2:
                if (Math.random() < 0.5) heavyAttack();
                break;
            case 3:
                if (Math.random() < 0.8) specialAttack();
                break;
        }
    }

    private void basicAttack() {
        if (direction == Direction.LEFT) {
            curAnimation = attackLeft;
        } else {
            curAnimation = attackRight;
        }

        System.out.println("Boss uses BASIC attack!");
        attackCooldown = 90;



    }

    private void heavyAttack() {
        if (direction == Direction.LEFT) {
            curAnimation = attackLeft;
        } else {
            curAnimation = attackRight;
        }

        System.out.println("Boss uses HEAVY attack!");
        attackCooldown = 120;
    }

    private void specialAttack() {
        if (direction == Direction.LEFT) {
            curAnimation = attackLeft;
        } else {
            curAnimation = attackRight;
        }

        System.out.println("Boss uses SPECIAL attack!");
        attackCooldown = 150;
    }

    @Override
    public boolean handleObjectCollision(GameObject object)
    {
        return false;
    }

// use the direction to face the correct way



}