package entities;

import gamestates.Playing;
import levels.Level;
import utilz.LoadSave;
import static utilz.Constants.EnemyConstant.*;

import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class EnemyManager {

    private Playing playing;
    private BufferedImage[][] crabArr;
    private ArrayList<Crab> crabs = new ArrayList<>();

    public EnemyManager(Playing playing){
        this.playing = playing;
        loadEnemyImgs();
        System.out.println("Size of Crabs:  " + crabs.size());
    }

    public void loadEnemies(Level level) {
        crabs = level.getCrabs();
    }
        
    public void update(int[][] lvlData, Player player) {
        boolean isAnyActive = false;
        for(Crab c : crabs){
            if (c.isActive()) {
                c.update(lvlData, player);
                isAnyActive = true;
            }
        }
        if (!isAnyActive) {
            playing.setLevelCompleted(true);
        }
    }

    public void draw(Graphics g, int xLvlOffset) {
        drawCrabs(g, xLvlOffset);
    }
                
    private void drawCrabs(Graphics g, int xLvlOffset) {
        for (Crab c : crabs) {
            if (c.isActive()) {
                g.drawImage(crabArr[c.getEnemyState()][c.getAniIndex()], 
                (int) c.getHitbox().x - xLvlOffset - CRAB_DRAWOFFSET_X + c.flipX(), 
                (int) c.getHitbox().y - CRAB_DRAWOFFSET_Y, 
                CRAB_WIDTH * c.flipW(), CRAB_HEIGHT, null);

                //c.drawHitbox(g, xLvlOffset);
                // c.drawAttackBox(g, xLvlOffset);
            }
        }
    }

    public void checkEnemyHit(Rectangle2D.Float attackBox){
        for(Crab c : crabs){
            if (c.isActive()) {
                if (attackBox.intersects(c.getHitbox())) {
                    c.hurt(10);
                    return;
                }
            }
            
        }
    }
        
    private void loadEnemyImgs() {
        crabArr = new BufferedImage[5][9];
        BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.CRAB_SPRITE);
        for (int j = 0; j < crabArr.length; j++) {
            for (int i = 0; i < crabArr[j].length; i++){
                crabArr [j][i]= temp.getSubimage(i * CRAB_WIDTH_DEFAULT, j * CRAB_HEIGHT_DEFAULT, CRAB_WIDTH_DEFAULT, CRAB_HEIGHT_DEFAULT);
            }
        }
    }

    public void resetAllEnemies() {
        for(Crab c : crabs){
            c.resetEnemy();
        }
    }

    
}
