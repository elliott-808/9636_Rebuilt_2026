// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.AddressableLEDBufferView;
import edu.wpi.first.wpilibj.LEDPattern;

public class LEDs extends SubsystemBase {
  /** Creates a new LEDs. */
  private AddressableLED led;
  private AddressableLEDBuffer ledBuffer;
  private int rainbowFirstPixelHue = 0;


  public LEDs() {

        led = new AddressableLED(9);
         ledBuffer = new AddressableLEDBuffer(150);
    led.setLength(ledBuffer.getLength());
    led.setData(ledBuffer);
    led.start();

  }

   private void rainbow() {
    for (var i = 0; i < ledBuffer.getLength(); i++) {
      final var hue = (rainbowFirstPixelHue + (i * 180 / ledBuffer.getLength())) % 180;
      ledBuffer.setHSV(i, hue, 255, 128);
    }
    rainbowFirstPixelHue += 3;
    rainbowFirstPixelHue %= 180; 
  }
   
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    rainbow();
    led.setData(ledBuffer);
  }
}
