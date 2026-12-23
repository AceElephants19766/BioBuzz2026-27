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

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(12, 61, Math.toRadians(0)))
                .waitSeconds(5)
                .setTangent(Math.toRadians(0))
                        .splineToSplineHeading(new Pose2d(52, 24, Math.toRadians()))
                .waitSeconds(0.1)
                .lineToX(54)
                .waitSeconds(3)
                /*.lineToX(45)
                .strafeToLinearHeading(new Vector2d(36, -56), Math.toRadians(270))
                .waitSeconds(3)
                .strafeTo(new Vector2d(24, -30))
                .waitSeconds(0.1)*/
                        .setTangent(Math.toRadians(180))
                        .splineToConstantHeading(new Vector2d(43, -5), Math.toRadians(270))
                        .setTangent(Math.toRadians(270))
                        .splineToSplineHeading(new Pose2d(24, -54, Math.toRadians(270)), Math.toRadians(270))
                .waitSeconds(3)
                .strafeTo(new Vector2d(56, -48))
                .build());

        Image customField = null;
        try {
            customField = ImageIO.read(new File("C:/Users/Owner/Desktop/biobuzz field for RR.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        meepMeep.setBackground(customField)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}