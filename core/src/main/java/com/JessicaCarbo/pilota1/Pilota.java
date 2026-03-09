package com.JessicaCarbo.pilota1;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;


public class Pilota extends ApplicationAdapter {
    private SpriteBatch batch;
    public FitViewport viewport;
    Texture pilotaTexture;
    float posx, posy, velx, vely;

    @Override
    public void create() {
        batch = new SpriteBatch();
        viewport = new FitViewport(8, 5); // 8x5 unitats (amplada x alçada)

        posx = posy = 0f;
        velx = vely = 2f;

        Pixmap pilotaPixmap = new Pixmap(100,100,Pixmap.Format.RGBA8888);
        pilotaPixmap.setColor(Color.RED);
        pilotaPixmap.fillCircle(50,50,50); // posx, posy, radi
        pilotaTexture = new Texture(pilotaPixmap);
    }

    @Override
    public void render() {
        // 1- INPUTS (controls usuari)...

        // 2- CALCULEM
        // primera prova: increment 0.01mts per iteració
        float delta = Gdx.graphics.getDeltaTime();
        posx = posx + velx * delta;
        posy = posy + vely * delta;
        //rebote horizontal
        if(posx <0){
            posx=0;
            velx = -velx;
        } else if (posx + 1 > viewport.getWorldWidth()) {
            posx = viewport.getWorldWidth() - 1;
            velx = -velx;
        }
        //rebote vertical
        if (posy < 0) {
            posy = 0;
            vely = -vely;
        } else if (posy + 1 > viewport.getWorldHeight()) {
            posy = viewport.getWorldHeight() - 1;
            vely = -vely;
        }

        // pintem background de color
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        // PUNT CLAU: ajustem càmera per traduir resolucions quan pintem
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        // pintem!
        batch.begin();
        // ...instruccions de dibuix amb "coordenades virtuals"...
        batch.draw(pilotaTexture,posx,posy,1f,1f);
        batch.end();
    }

    // SUPER IMPORTANT, sense resize no funciona el Viewport
    // és un error típic oblidar aquest mètode, esteu avisats
    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}
