package entities;

import static utilz.Constants.EnemyConstant.*;

// import java.awt.Color;
import java.awt.geom.Rectangle2D;

import static utilz.Constants.Directions.*;

import main.Game;

public class Crab extends Enemy{

	//attack box
	
	private int attackBoxOffsetX;

    public Crab(float x, float y){
        super(x, y, CRAB_WIDTH, CRAB_HEIGHT, CRAB);
        initHitbox(22, 19);
        initAttackBox();
		
	}

	
	private void initAttackBox() {
		attackBox = new Rectangle2D.Float(x, y, (int)82 * Game.SCALE, (int)19 * Game.SCALE);
		attackBoxOffsetX = (int)(Game.SCALE * 30);
	}


	public void update(int[][] lvlData, Player player) {
		updateBehaviour(lvlData, player);
		updateAnimationTick();
		updateAttackBox();
	}

	private void updateAttackBox() {
		attackBox.x = hitbox.x - attackBoxOffsetX;
		attackBox.y = hitbox.y;
	}


	private void updateBehaviour(int[][] lvlData, Player player) {
		if (firstUpdate) {
            firstUpdateCheck(lvlData);
		}

		if (inAir) {
			updateInAir(lvlData);
		} else {
			switch (state) {
				case IDLE:
					newState(RUNNING);
					break;
				case RUNNING:
					if (canSeePlayer(lvlData, player)) {
						turnTowardsPlayer(player);
						if (isPlayerForAttack(player)) {
							newState(ATTACK);
						}
					}
					
					move(lvlData);
					break;
				case ATTACK:
					if (aniIndex == 0) {
						attackChecked = false;
					}
					if (aniIndex == 3 && !attackChecked) {
						checkEnemyHit(attackBox, player);
					}
					break;
				case HIT:
					break;
			}
		}

	}


	public int flipX(){
		if (walkDir == RIGHT) {
			return width;
		}else{
			return 0;
		}
	}

	public int flipW(){
		if (walkDir == RIGHT) {
			return -1;
		}else
			return 1;
	}
    
     
}
