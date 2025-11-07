package gamecharacters;


import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.Direction;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;
import java.awt.image.BufferedImage;

// work on take damage method
// talk to the player team
// we are using hitboxes
//
 // what is the boss going to interact with the player and the ground.

public class LevelBoss extends GameCharacter
{
    private int attackCooldown = 0; // frames until next attack allowed
    private int attackPhase = 1;// 1 = normal, 2 = enraged, etc.

    private int attackPower =25;

    private int frameCounter = 0;


    // === Boss-specific animations ===
    private Animation heavyAttackLeft, heavyAttackRight;
    private Animation specialAttackLeft, specialAttackRight;



    public LevelBoss(String name,
                     int x, int y, int z,
                     int scaleWidth, int scaleHeight)
    {
        super(name, NinjaGameObjectType.LEVEL_BOSS,
                x, y, scaleWidth, scaleHeight);
        System.out.println("LevelBoss spawned at " + x + ", " + y);

    }

    @Override
    public void initializeStatus()
    {
        // The boss should be stronger and slower than regular enemies
        speed = 5;                 // slower but powerful
        setTotalHealth(1000);      // high HP for a boss
        setCurHealth(1000);
        gravity = 10;

        curAnimation = idle;       // start idle
    }

    @Override
    public void initializeAnimations()
    {

// Idle animation (now using spritesheet)
// Suppose your sheet has 4 frames in 1 row — adjust rows/cols/frames as needed
        Spritesheet idleSheet = new Spritesheet("boss_idle/bossIdleSheet.png", 1, 2, 2, false);
        idle = new Animation(idleSheet, scaleWidth, scaleHeight);
        idle.setSpeed(5);


// Walk right animation (temporarily we can reuse attack sprite if needed)
// walking right is 3
        Spritesheet walkRightSheet = new Spritesheet("boss_walking/boss_walking_right_sheet.png", 4, 1, 4, false);
        walkRight = new Animation(walkRightSheet, scaleWidth, scaleHeight);
        walkRight.setSpeed(5);
        runRight = walkRight;
// Walk left animation
// walking left is 2
        Spritesheet walkLeftSheet = new Spritesheet("boss_walking/boss_walking_left_sheet.png", 4, 1, 4, false);
        walkLeft = new Animation(walkLeftSheet, scaleWidth, scaleHeight);
        walkLeft.setSpeed(5);
        runLeft = walkLeft;
        runLeft.setSpeed(6);

// Attack animations



        // ====== BASIC ATTACKS ======
        Spritesheet attackRightSheet = new Spritesheet(
                "boss_attack/boss_atack_right_sheet.png", 1, 3, 3);
        attackRight = new Animation(attackRightSheet, (int)(scaleWidth * 1.2), scaleHeight);
        attackRight.setSpeed(4);

        Spritesheet attackLeftSheet = new Spritesheet(
                "boss_attack/boss_attack_left_sheet.png", 1, 3, 3, false);
        attackLeft = new Animation(attackLeftSheet, (int)(scaleWidth * 1.2), scaleHeight);
        attackLeft.setSpeed(4);

/*




// ====== HEAVY ATTACK (Phase 2) ======
        Spritesheet heavyRightSheet = new Spritesheet("boss_attack/boss_heavy_right.png", 3, 1, 3);
        heavyAttackRight = new Animation(heavyRightSheet, (int)(scaleWidth * 1.3), scaleHeight);
        heavyAttackRight.setSpeed(3);

        Spritesheet heavyLeftSheet = new Spritesheet("boss_attack/boss_heavy_left.png", 3, 1, 3, false);
        heavyAttackLeft = new Animation(heavyLeftSheet, (int)(scaleWidth * 1.3), scaleHeight);
        heavyAttackLeft.setSpeed(3);

        // ====== SPECIAL ATTACK (Phase 3) ======
        Spritesheet specialRightSheet = new Spritesheet(
                "boss_attack/boss_special_right.png", 4, 1, 4);
        specialAttackRight = new Animation(specialRightSheet, (int)(scaleWidth * 1.4), scaleHeight);
        specialAttackRight.setSpeed(2);

        Spritesheet specialLeftSheet = new Spritesheet(
                "boss_attack/boss_special_left.png", 4, 1, 4, false);
        specialAttackLeft = new Animation(specialLeftSheet, (int)(scaleWidth * 1.4), scaleHeight);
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


        The movement & behavior cycle

The boss uses a counter called frameCounter to decide what to do over time.
As the game updates every frame (usually 60 times per second), the counter goes up each frame.
Here’s the pattern:
Frames 0–39: Move right (velX = speed) and play the walkRight animation.
Frames 40–79: Move left (velX = -speed) and play the walkLeft animation.
Frames 80–99: Stop moving (velX = 0) and play the idle animation.
Frame 100: Still idle, but you could trigger an attack here (it’s commented out for now).
Reset the cycle
Each frame, the counter increases by 1: frameCounter++.
When it hits 120, it resets to 0 — meaning the boss repeats this same 120-frame pattern
(about every 2 seconds if running at 60 FPS).
Attack cooldown (commented out)

The code for managing the delay between attacks (attackCooldown) is present but commented out — so it’s not doing anything right now.
*/
    }



    public void update(GameObjects objects) {

        super.update(objects);

        // Movement & behavior cycle
        if (frameCounter < 40) {
            velX = speed;
            curAnimation = walkRight;
            //direction = Direction.RIGHT;
        } else if (frameCounter < 60) {
            velX = -speed;
            curAnimation = walkLeft;
            //direction = Direction.LEFT;
        } else if (frameCounter >= 80 && frameCounter < 120) {
            velX = 0;
            curAnimation = idle;
            performAttack();
        }



            // Increment and reset the cycle
            frameCounter++;
            if (frameCounter == 120) frameCounter = 0;

        //System.out.println("Frame: " + frameCounter + " | Current animation: " + curAnimation.getName());


        // Reduce cooldown between attacks
           // if (attackCooldown > 0) attackCooldown--;
        }


// this would be called when it gets hit by a player
    public void takeDamage(int damage)
    {
        setCurHealth(getCurHealth() - damage);

        if(getCurHealth()==0) {
            System.out.println("BOSS is DEAD");
        }
        else {
            // Optional: play a hurt animation
            System.out.println(getName() + " took " + damage + " damage! Health now: " + getCurHealth());
        }

        if (getCurHealth() <= 0) {
            // call die here
            getDieRightAnimation();
        }
    }
//Do a do dameg method that looks at the bosses attack phases and make the attack power to a certain number have this called by the diffentic methods
// have a int attack power have 25 but the default attack power.
    // have it do 25 is phase 1 and so on uping by 75
    // and it changes the attack power to that number



    /**
     * Adjusts the boss's attack power based on its current phase.
     * Phase 1: 25 damage
     * Phase 2: 100 damage
     * Phase 3: 175 damage
     */
    public void doDamage() {
        double healthPercent = (double) getCurHealth() / getTotalHealth();

        // Determine the attack phase from remaining health
        if (healthPercent > 0.6) {
            attackPhase = 1;
            attackPower = 25;
        } else if (healthPercent > 0.3) {
            attackPhase = 2;
            attackPower = 50;
        } else {
            attackPhase = 3;
            attackPower = 75;
        }

        System.out.println("Boss attack phase: " + attackPhase + " | Attack power set to: " + attackPower);
    }




    // =============================
    // Attack logic by phase
    // =============================
    private void performAttack() {
       // if (attackCooldown > 0) return;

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
// add this to master
    private void basicAttack() {
        doDamage(); // updates attackPower based on current phase
        curAnimation = (direction == Direction.LEFT) ? attackLeft : attackRight;
        System.out.println("Boss uses BASIC attack!");
        attackCooldown = 90;
    }

    private void heavyAttack() {
        doDamage(); // updates attackPower based on current phase
        curAnimation = (direction == Direction.LEFT) ? attackLeft : attackRight;
        System.out.println("Boss uses HEAVY attack!");
        attackCooldown = 120;
    }

    private void specialAttack() {
        doDamage(); // updates attackPower based on current phase
        curAnimation = (direction == Direction.LEFT) ? attackLeft : attackRight;
        System.out.println("Boss uses SPECIAL attack!");
        attackCooldown = 150;
    }

    @Override
    public boolean handleObjectCollision(GameObject go)
    {
        boolean handled = true;

        switch (go.getType())
        {
            case NinjaGameObjectType.PLAYER:
                // When boss collides with player, trigger an attack
                handleCollision(go);  // Resolve overlap (prevents clipping)
                performAttack();
                takeDamage(25);         // Decide what kind of attack to do
                break;

            /*case NinjaGameObjectType.PLAYER_ATTACK:
                // If the boss is hit by a player attack, take damage
                handleCollision(go);
                takeDamage(25);       // You can adjust the damage value or read it from the attack
                //performAttack();      // Recalculate attack phase after taking damage
                break;*/

            default:
                // Let the superclass handle all other generic collisions
                handled = super.handleObjectCollision(go);
                break;
        }

        return handled;
    }

// use the direction to face the correct way

}