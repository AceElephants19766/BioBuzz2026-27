package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class MeepMeepTesting {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(600);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(12.5, 61, 0))
                .waitSeconds(5)
                .lineToX(58)
                .strafeToLinearHeading(new Vector2d(32, -50), Math.toRadians(250))
                .waitSeconds(5)
                .strafeToLinearHeading(new Vector2d(60, -35), Math.toRadians(270))
                .build());

        Image customField = null;
        try {
            customField = ImageIO.read(new File("C:/Users/Owner/Desktop/biobuzz field for RR.jpg"));
        }
        catch (IOException e) {
            e.printStackTrace();
        }

        meepMeep.setBackground(customField)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}