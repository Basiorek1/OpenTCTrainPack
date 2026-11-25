//FMT-Marker DFM-1.0
//Creator: IceWelder

package trainaddon.client.render.locomotive.diseal;

import tmt.ModelConverter;
import tmt.ModelRendererTurbo;

/** This file was exported via the (Default) FlansMod Exporter of<br>
 *  FMT (Fex's Modelling Toolbox) v.2.7.7 &copy; 2026 - Fexcraft.net<br>
 *  All rights reserved. For this Model's License contact the Author/Creator.
 */
public class Model303D_Bogie extends ModelConverter {

	private int textureX = 256;
	private int textureY = 256;

	public Model303D_Bogie(){
		bodyModel = new ModelRendererTurbo[105];
		//
		bodyModel[0] = new ModelRendererTurbo(this, 15, 5, textureX, textureY); // Box 61cp
		bodyModel[0].addShapeBox(0, 0, 0, 10, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0);
		bodyModel[0].setRotationPoint(10.0f, 7.0f, 7.0f);

		bodyModel[1] = new ModelRendererTurbo(this, 175, 4, textureX, textureY); // Box 61cp
		bodyModel[1].addShapeBox(0, 0, 0, 10, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0);
		bodyModel[1].setRotationPoint(-5.0f, 7.0f, 7.0f);

		bodyModel[2] = new ModelRendererTurbo(this, 233, 3, textureX, textureY); // Box 61cp
		bodyModel[2].addShapeBox(0, 0, 0, 10, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0);
		bodyModel[2].setRotationPoint(-20.0f, 7.0f, 7.0f);

		bodyModel[3] = new ModelRendererTurbo(this, 129, 0, textureX, textureY); // Box 61cp
		bodyModel[3].addShapeBox(0, 0, 0, 20, 3, 1, 0, 0, 0, 0, 0, -2, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[3].setRotationPoint(0.0f, 1.0f, 6.0f);

		bodyModel[4] = new ModelRendererTurbo(this, 86, 0, textureX, textureY); // Box 61cp
		bodyModel[4].addShapeBox(0, 0, 0, 20, 3, 1, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[4].setRotationPoint(-20.0f, 1.0f, 6.0f);

		bodyModel[5] = new ModelRendererTurbo(this, 90, 19, textureX, textureY); // Box 61cp
		bodyModel[5].addShapeBox(0, 0, 0, 1, 4, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[5].setRotationPoint(19.0f, 3.0f, 7.0f);

		bodyModel[6] = new ModelRendererTurbo(this, 85, 19, textureX, textureY); // Box 61cp
		bodyModel[6].addShapeBox(0, 0, 0, 1, 4, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[6].setRotationPoint(-20.0f, 3.0f, 7.0f);

		bodyModel[7] = new ModelRendererTurbo(this, 229, 14, textureX, textureY); // Box 61cp
		bodyModel[7].addShapeBox(0, 0, 0, 2, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0);
		bodyModel[7].setRotationPoint(14.0f, 4.0f, 7.0f);

		bodyModel[8] = new ModelRendererTurbo(this, 222, 14, textureX, textureY); // Box 61cp
		bodyModel[8].addShapeBox(0, 0, 0, 2, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0);
		bodyModel[8].setRotationPoint(-1.0f, 4.0f, 7.0f);

		bodyModel[9] = new ModelRendererTurbo(this, 215, 14, textureX, textureY); // Box 61cp
		bodyModel[9].addShapeBox(0, 0, 0, 2, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0);
		bodyModel[9].setRotationPoint(-16.0f, 4.0f, 7.0f);

		bodyModel[10] = new ModelRendererTurbo(this, 29, 13, textureX, textureY); // Box 61cp
		bodyModel[10].addShapeBox(0, 0, 0, 2, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[10].setRotationPoint(14.0f, 3.0f, 7.0f);

		bodyModel[11] = new ModelRendererTurbo(this, 181, 10, textureX, textureY); // Box 61cp
		bodyModel[11].addShapeBox(0, 0, 0, 2, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[11].setRotationPoint(-1.0f, 3.0f, 7.0f);

		bodyModel[12] = new ModelRendererTurbo(this, 233, 9, textureX, textureY); // Box 61cp
		bodyModel[12].addShapeBox(0, 0, 0, 2, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[12].setRotationPoint(-16.0f, 3.0f, 7.0f);

		bodyModel[13] = new ModelRendererTurbo(this, 81, 5, textureX, textureY); // Box 61cp
		bodyModel[13].addBox(0, 0, 0, 1, 1, 12, 0f);
		bodyModel[13].setRotationPoint(14.5f, 5.0f, -6.0f);

		bodyModel[14] = new ModelRendererTurbo(this, 54, 5, textureX, textureY); // Box 61cp
		bodyModel[14].addBox(0, 0, 0, 1, 1, 12, 0f);
		bodyModel[14].setRotationPoint(-0.5f, 5.0f, -6.0f);

		bodyModel[15] = new ModelRendererTurbo(this, 27, 5, textureX, textureY); // Box 61cp
		bodyModel[15].addBox(0, 0, 0, 1, 1, 12, 0f);
		bodyModel[15].setRotationPoint(-15.5f, 5.0f, -6.0f);

		bodyModel[16] = new ModelRendererTurbo(this, 153, 5, textureX, textureY); // Box 61cp
		bodyModel[16].addBox(-4.5f, -4.5f, 0, 9, 9, 0, 0f);
		bodyModel[16].setRotationPoint(-15.0f, 5.5f, -6.0f);

		bodyModel[17] = new ModelRendererTurbo(this, 43, 0, textureX, textureY); // Box 61cp
		bodyModel[17].addShapeBox(0, 0, 0, 20, 3, 1, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[17].setRotationPoint(-20.0f, 1.0f, -7.0f);

		bodyModel[18] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Box 61cp
		bodyModel[18].addShapeBox(0, 0, 0, 20, 3, 1, 0, 0, 0, 0, 0, -2, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[18].setRotationPoint(0.0f, 1.0f, -7.0f);

		bodyModel[19] = new ModelRendererTurbo(this, 80, 19, textureX, textureY); // Box 61cp
		bodyModel[19].addShapeBox(0, 0, 0, 1, 4, 1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[19].setRotationPoint(19.0f, 3.0f, -8.0f);

		bodyModel[20] = new ModelRendererTurbo(this, 206, 3, textureX, textureY); // Box 61cp
		bodyModel[20].addShapeBox(0, 0, 0, 10, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0);
		bodyModel[20].setRotationPoint(10.0f, 7.0f, -8.0f);

		bodyModel[21] = new ModelRendererTurbo(this, 233, 0, textureX, textureY); // Box 61cp
		bodyModel[21].addShapeBox(0, 0, 0, 10, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0);
		bodyModel[21].setRotationPoint(-5.0f, 7.0f, -8.0f);

		bodyModel[22] = new ModelRendererTurbo(this, 206, 0, textureX, textureY); // Box 61cp
		bodyModel[22].addShapeBox(0, 0, 0, 10, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0);
		bodyModel[22].setRotationPoint(-20.0f, 7.0f, -8.0f);

		bodyModel[23] = new ModelRendererTurbo(this, 75, 19, textureX, textureY); // Box 61cp
		bodyModel[23].addShapeBox(0, 0, 0, 1, 4, 1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[23].setRotationPoint(-20.0f, 3.0f, -8.0f);

		bodyModel[24] = new ModelRendererTurbo(this, 208, 14, textureX, textureY); // Box 61cp
		bodyModel[24].addShapeBox(0, 0, 0, 2, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0);
		bodyModel[24].setRotationPoint(-16.0f, 4.0f, -8.0f);

		bodyModel[25] = new ModelRendererTurbo(this, 22, 11, textureX, textureY); // Box 61cp
		bodyModel[25].addShapeBox(0, 0, 0, 2, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0);
		bodyModel[25].setRotationPoint(-1.0f, 4.0f, -8.0f);

		bodyModel[26] = new ModelRendererTurbo(this, 15, 11, textureX, textureY); // Box 61cp
		bodyModel[26].addShapeBox(0, 0, 0, 2, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0);
		bodyModel[26].setRotationPoint(14.0f, 4.0f, -8.0f);

		bodyModel[27] = new ModelRendererTurbo(this, 213, 9, textureX, textureY); // Box 61cp
		bodyModel[27].addShapeBox(0, 0, 0, 2, 1, 1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[27].setRotationPoint(-16.0f, 3.0f, -8.0f);

		bodyModel[28] = new ModelRendererTurbo(this, 206, 9, textureX, textureY); // Box 61cp
		bodyModel[28].addShapeBox(0, 0, 0, 2, 1, 1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[28].setRotationPoint(-1.0f, 3.0f, -8.0f);

		bodyModel[29] = new ModelRendererTurbo(this, 195, 7, textureX, textureY); // Box 61cp
		bodyModel[29].addShapeBox(0, 0, 0, 2, 1, 1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[29].setRotationPoint(14.0f, 3.0f, -8.0f);

		bodyModel[30] = new ModelRendererTurbo(this, 0, 11, textureX, textureY); // Box 61cp
		bodyModel[30].addShapeBox(0, 0, 0, 1, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f);
		bodyModel[30].setRotationPoint(14.5f, 5.0f, 6.0f);

		bodyModel[31] = new ModelRendererTurbo(this, 175, 10, textureX, textureY); // Box 61cp
		bodyModel[31].addShapeBox(0, 0, 0, 1, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f);
		bodyModel[31].setRotationPoint(-0.5f, 5.0f, 6.0f);

		bodyModel[32] = new ModelRendererTurbo(this, 29, 8, textureX, textureY); // Box 61cp
		bodyModel[32].addShapeBox(0, 0, 0, 1, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f);
		bodyModel[32].setRotationPoint(-15.5f, 5.0f, 6.0f);

		bodyModel[33] = new ModelRendererTurbo(this, 189, 7, textureX, textureY); // Box 61cp
		bodyModel[33].addShapeBox(0, 0, 0, 1, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f);
		bodyModel[33].setRotationPoint(-15.5f, 5.0f, -8.5f);

		bodyModel[34] = new ModelRendererTurbo(this, 247, 6, textureX, textureY); // Box 61cp
		bodyModel[34].addShapeBox(0, 0, 0, 1, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f);
		bodyModel[34].setRotationPoint(-0.5f, 5.0f, -8.5f);

		bodyModel[35] = new ModelRendererTurbo(this, 220, 6, textureX, textureY); // Box 61cp
		bodyModel[35].addShapeBox(0, 0, 0, 1, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f);
		bodyModel[35].setRotationPoint(14.5f, 5.0f, -8.5f);

		bodyModel[36] = new ModelRendererTurbo(this, 55, 19, textureX, textureY); // Box 61cp
		bodyModel[36].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[36].setRotationPoint(10.1f, 3.75f, 6.75f);
		bodyModel[36].rotateAngleZ = 0.34906584f;

		bodyModel[37] = new ModelRendererTurbo(this, 50, 19, textureX, textureY); // Box 61cp
		bodyModel[37].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[37].setRotationPoint(10.1f, 4.75f, 6.75f);
		bodyModel[37].rotateAngleZ = 0.34906584f;

		bodyModel[38] = new ModelRendererTurbo(this, 45, 19, textureX, textureY); // Box 61cp
		bodyModel[38].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[38].setRotationPoint(10.1f, 5.75f, 6.75f);
		bodyModel[38].rotateAngleZ = 0.34906584f;

		bodyModel[39] = new ModelRendererTurbo(this, 25, 19, textureX, textureY); // Box 61cp
		bodyModel[39].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[39].setRotationPoint(-4.9f, 3.75f, 6.75f);
		bodyModel[39].rotateAngleZ = 0.34906584f;

		bodyModel[40] = new ModelRendererTurbo(this, 20, 19, textureX, textureY); // Box 61cp
		bodyModel[40].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[40].setRotationPoint(-4.9f, 4.75f, 6.75f);
		bodyModel[40].rotateAngleZ = 0.34906584f;

		bodyModel[41] = new ModelRendererTurbo(this, 15, 19, textureX, textureY); // Box 61cp
		bodyModel[41].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[41].setRotationPoint(-4.9f, 5.75f, 6.75f);
		bodyModel[41].rotateAngleZ = 0.34906584f;

		bodyModel[42] = new ModelRendererTurbo(this, 246, 18, textureX, textureY); // Box 61cp
		bodyModel[42].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[42].setRotationPoint(-19.9f, 3.75f, 6.75f);
		bodyModel[42].rotateAngleZ = 0.34906584f;

		bodyModel[43] = new ModelRendererTurbo(this, 178, 18, textureX, textureY); // Box 61cp
		bodyModel[43].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[43].setRotationPoint(-19.9f, 4.75f, 6.75f);
		bodyModel[43].rotateAngleZ = 0.34906584f;

		bodyModel[44] = new ModelRendererTurbo(this, 173, 18, textureX, textureY); // Box 61cp
		bodyModel[44].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[44].setRotationPoint(-19.9f, 5.75f, 6.75f);
		bodyModel[44].rotateAngleZ = 0.34906584f;

		bodyModel[45] = new ModelRendererTurbo(this, 153, 18, textureX, textureY); // Box 61cp
		bodyModel[45].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[45].setRotationPoint(10.1f, 5.75f, -8.25f);
		bodyModel[45].rotateAngleZ = 0.34906584f;

		bodyModel[46] = new ModelRendererTurbo(this, 148, 18, textureX, textureY); // Box 61cp
		bodyModel[46].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[46].setRotationPoint(10.1f, 4.75f, -8.25f);
		bodyModel[46].rotateAngleZ = 0.34906584f;

		bodyModel[47] = new ModelRendererTurbo(this, 143, 18, textureX, textureY); // Box 61cp
		bodyModel[47].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[47].setRotationPoint(10.1f, 3.75f, -8.25f);
		bodyModel[47].rotateAngleZ = 0.34906584f;

		bodyModel[48] = new ModelRendererTurbo(this, 123, 18, textureX, textureY); // Box 61cp
		bodyModel[48].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[48].setRotationPoint(-4.9f, 5.75f, -8.25f);
		bodyModel[48].rotateAngleZ = 0.34906584f;

		bodyModel[49] = new ModelRendererTurbo(this, 251, 17, textureX, textureY); // Box 61cp
		bodyModel[49].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[49].setRotationPoint(-4.9f, 4.75f, -8.25f);
		bodyModel[49].rotateAngleZ = 0.34906584f;

		bodyModel[50] = new ModelRendererTurbo(this, 241, 17, textureX, textureY); // Box 61cp
		bodyModel[50].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[50].setRotationPoint(-4.9f, 3.75f, -8.25f);
		bodyModel[50].rotateAngleZ = 0.34906584f;

		bodyModel[51] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[51].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[51].setRotationPoint(-10.6f, 3.75f, -8.25f);
		bodyModel[51].rotateAngleZ = -0.34906584f;

		bodyModel[52] = new ModelRendererTurbo(this, 138, 15, textureX, textureY); // Box 61cp
		bodyModel[52].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[52].setRotationPoint(-19.9f, 3.75f, -8.25f);
		bodyModel[52].rotateAngleZ = 0.34906584f;

		bodyModel[53] = new ModelRendererTurbo(this, 133, 15, textureX, textureY); // Box 61cp
		bodyModel[53].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[53].setRotationPoint(-19.9f, 4.75f, -8.25f);
		bodyModel[53].rotateAngleZ = 0.34906584f;

		bodyModel[54] = new ModelRendererTurbo(this, 128, 15, textureX, textureY); // Box 61cp
		bodyModel[54].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[54].setRotationPoint(-19.9f, 5.75f, -8.25f);
		bodyModel[54].rotateAngleZ = 0.34906584f;

		bodyModel[55] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Box 61cp
		bodyModel[55].addShapeBox(0, 0, 0, 2, 4, 1, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, -2, 0, -2, 0, 0, -2, 0, 0, 0, -2, 0);
		bodyModel[55].setRotationPoint(0.0f, 1.0f, 8.0f);

		bodyModel[56] = new ModelRendererTurbo(this, 201, 14, textureX, textureY); // Box 61cp
		bodyModel[56].addShapeBox(0, 0, 0, 2, 5, 1, 0, -1, 0, 0, 0, 0, 0, 0, 0, -0.5f, -1, 0, -0.5f, 0, -3, 0, -2, 0, 0, -2, 0, -0.5f, 0, -3, -0.5f);
		bodyModel[56].setRotationPoint(0.0f, 0.0f, 8.0f);

		bodyModel[57] = new ModelRendererTurbo(this, 194, 14, textureX, textureY); // Box 61cp
		bodyModel[57].addShapeBox(0, 0, 0, 2, 5, 1, 0, 0, 0, 0, -1, 0, 0, -1, 0, -0.5f, 0, 0, -0.5f, -2, 0, 0, 0, -3, 0, 0, -3, -0.5f, -2, 0, -0.5f);
		bodyModel[57].setRotationPoint(-2.0f, 0.0f, 8.0f);

		bodyModel[58] = new ModelRendererTurbo(this, 187, 14, textureX, textureY); // Box 61cp
		bodyModel[58].addShapeBox(0, 0, 0, 2, 5, 1, 0, 0, 0, 0, -1, 0, 0, -1, 0, -0.5f, 0, 0, -0.5f, -2, 0, 0, 0, -3, 0, 0, -3, -0.5f, -2, 0, -0.5f);
		bodyModel[58].setRotationPoint(-2.0f, 0.0f, -8.5f);

		bodyModel[59] = new ModelRendererTurbo(this, 245, 11, textureX, textureY); // Box 61cp
		bodyModel[59].addShapeBox(0, 0, 0, 2, 5, 1, 0, -1, 0, 0, 0, 0, 0, 0, 0, -0.5f, -1, 0, -0.5f, 0, -3, 0, -2, 0, 0, -2, 0, -0.5f, 0, -3, -0.5f);
		bodyModel[59].setRotationPoint(0.0f, 0.0f, -8.5f);

		bodyModel[60] = new ModelRendererTurbo(this, 0, 5, textureX, textureY); // Box 61cp
		bodyModel[60].addBox(0, 0, 0, 1, 1, 12, 0f);
		bodyModel[60].setRotationPoint(20.0f, 3.0f, -6.0f);

		bodyModel[61] = new ModelRendererTurbo(this, 123, 15, textureX, textureY); // Box 61cp
		bodyModel[61].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[61].setRotationPoint(20.0f, 3.0f, -7.0f);

		bodyModel[62] = new ModelRendererTurbo(this, 6, 11, textureX, textureY); // Box 61cp
		bodyModel[62].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0);
		bodyModel[62].setRotationPoint(20.0f, 3.0f, 6.0f);

		bodyModel[63] = new ModelRendererTurbo(this, 160, 4, textureX, textureY); // Box 61cp
		bodyModel[63].addBox(0, 0, 0, 1, 1, 12, 0f);
		bodyModel[63].setRotationPoint(-21.0f, 3.0f, -6.0f);

		bodyModel[64] = new ModelRendererTurbo(this, 240, 9, textureX, textureY); // Box 61cp
		bodyModel[64].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0);
		bodyModel[64].setRotationPoint(-21.0f, 3.0f, 6.0f);

		bodyModel[65] = new ModelRendererTurbo(this, 198, 4, textureX, textureY); // Box 61cp
		bodyModel[65].addShapeBox(0, 0, 0, 1, 1, 1, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[65].setRotationPoint(-21.0f, 3.0f, -7.0f);

		bodyModel[66] = new ModelRendererTurbo(this, 218, 0, textureX, textureY); // Box 61cp
		bodyModel[66].addBox(0, 0, 0, 1, 1, 12, 0f);
		bodyModel[66].setRotationPoint(6.5f, 3.0f, -6.0f);

		bodyModel[67] = new ModelRendererTurbo(this, 191, 0, textureX, textureY); // Box 61cp
		bodyModel[67].addBox(0, 0, 0, 1, 1, 12, 0f);
		bodyModel[67].setRotationPoint(-7.5f, 3.0f, -6.0f);

		bodyModel[68] = new ModelRendererTurbo(this, 172, 0, textureX, textureY); // Box 61cp
		bodyModel[68].addBox(0, 0, 0, 13, 1, 2, 0f);
		bodyModel[68].setRotationPoint(-6.5f, 3.0f, -1.0f);

		bodyModel[69] = new ModelRendererTurbo(this, 0, 5, textureX, textureY); // Box 61cp
		bodyModel[69].addBox(0, 0, 0, 2, 3, 2, 0f);
		bodyModel[69].setRotationPoint(-1.0f, 0.0f, -1.0f);

		bodyModel[70] = new ModelRendererTurbo(this, 118, 15, textureX, textureY); // Box 61cp
		bodyModel[70].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[70].setRotationPoint(10.0f, 4.0f, 7.0f);

		bodyModel[71] = new ModelRendererTurbo(this, 113, 15, textureX, textureY); // Box 61cp
		bodyModel[71].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[71].setRotationPoint(4.0f, 4.0f, 7.0f);

		bodyModel[72] = new ModelRendererTurbo(this, 108, 15, textureX, textureY); // Box 61cp
		bodyModel[72].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[72].setRotationPoint(-5.0f, 4.0f, 7.0f);

		bodyModel[73] = new ModelRendererTurbo(this, 236, 14, textureX, textureY); // Box 61cp
		bodyModel[73].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[73].setRotationPoint(-11.0f, 4.0f, 7.0f);

		bodyModel[74] = new ModelRendererTurbo(this, 15, 8, textureX, textureY); // Box 61cp
		bodyModel[74].addShapeBox(0, 0, 0, 7, 1, 1, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[74].setRotationPoint(4.0f, 3.0f, 7.0f);

		bodyModel[75] = new ModelRendererTurbo(this, 175, 7, textureX, textureY); // Box 61cp
		bodyModel[75].addShapeBox(0, 0, 0, 7, 1, 1, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[75].setRotationPoint(-11.0f, 3.0f, 7.0f);

		bodyModel[76] = new ModelRendererTurbo(this, 88, 10, textureX, textureY); // Box 61cp
		bodyModel[76].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[76].setRotationPoint(-11.0f, 4.0f, -8.0f);

		bodyModel[77] = new ModelRendererTurbo(this, 61, 10, textureX, textureY); // Box 61cp
		bodyModel[77].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[77].setRotationPoint(-5.0f, 4.0f, -8.0f);

		bodyModel[78] = new ModelRendererTurbo(this, 88, 5, textureX, textureY); // Box 61cp
		bodyModel[78].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[78].setRotationPoint(4.0f, 4.0f, -8.0f);

		bodyModel[79] = new ModelRendererTurbo(this, 61, 5, textureX, textureY); // Box 61cp
		bodyModel[79].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[79].setRotationPoint(10.0f, 4.0f, -8.0f);

		bodyModel[80] = new ModelRendererTurbo(this, 233, 6, textureX, textureY); // Box 61cp
		bodyModel[80].addShapeBox(0, 0, 0, 7, 1, 1, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[80].setRotationPoint(-11.0f, 3.0f, -8.0f);

		bodyModel[81] = new ModelRendererTurbo(this, 206, 6, textureX, textureY); // Box 61cp
		bodyModel[81].addShapeBox(0, 0, 0, 7, 1, 1, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[81].setRotationPoint(4.0f, 3.0f, -8.0f);

		bodyModel[82] = new ModelRendererTurbo(this, 134, 5, textureX, textureY); // Box 61cp
		bodyModel[82].addBox(-4.5f, -4.5f, 0, 9, 9, 0, 0f);
		bodyModel[82].setRotationPoint(0.0f, 5.5f, -6.0f);

		bodyModel[83] = new ModelRendererTurbo(this, 115, 5, textureX, textureY); // Box 61cp
		bodyModel[83].addBox(-4.5f, -4.5f, 0, 9, 9, 0, 0f);
		bodyModel[83].setRotationPoint(15.0f, 5.5f, -6.0f);

		bodyModel[84] = new ModelRendererTurbo(this, 96, 5, textureX, textureY); // Box 61cp
		bodyModel[84].addBox(-4.5f, -4.5f, 0, 9, 9, 0, 0f);
		bodyModel[84].setRotationPoint(15.0f, 5.5f, 6.0f);

		bodyModel[85] = new ModelRendererTurbo(this, 69, 5, textureX, textureY); // Box 61cp
		bodyModel[85].addBox(-4.5f, -4.5f, 0, 9, 9, 0, 0f);
		bodyModel[85].setRotationPoint(0.0f, 5.5f, 6.0f);

		bodyModel[86] = new ModelRendererTurbo(this, 42, 5, textureX, textureY); // Box 61cp
		bodyModel[86].addBox(-4.5f, -4.5f, 0, 9, 9, 0, 0f);
		bodyModel[86].setRotationPoint(-15.0f, 5.5f, 6.0f);

		bodyModel[87] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[87].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[87].setRotationPoint(-10.6f, 4.75f, -8.25f);
		bodyModel[87].rotateAngleZ = -0.34906584f;

		bodyModel[88] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[88].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[88].setRotationPoint(-10.6f, 5.75f, -8.25f);
		bodyModel[88].rotateAngleZ = -0.34906584f;

		bodyModel[89] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[89].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[89].setRotationPoint(4.4f, 3.75f, -8.25f);
		bodyModel[89].rotateAngleZ = -0.34906584f;

		bodyModel[90] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[90].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[90].setRotationPoint(4.4f, 4.75f, -8.25f);
		bodyModel[90].rotateAngleZ = -0.34906584f;

		bodyModel[91] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[91].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[91].setRotationPoint(4.4f, 5.75f, -8.25f);
		bodyModel[91].rotateAngleZ = -0.34906584f;

		bodyModel[92] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[92].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[92].setRotationPoint(19.4f, 3.75f, -8.25f);
		bodyModel[92].rotateAngleZ = -0.34906584f;

		bodyModel[93] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[93].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[93].setRotationPoint(19.4f, 3.75f, -8.25f);
		bodyModel[93].rotateAngleZ = -0.34906584f;

		bodyModel[94] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[94].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[94].setRotationPoint(19.4f, 4.75f, -8.25f);
		bodyModel[94].rotateAngleZ = -0.34906584f;

		bodyModel[95] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[95].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[95].setRotationPoint(19.4f, 5.75f, -8.25f);
		bodyModel[95].rotateAngleZ = -0.34906584f;

		bodyModel[96] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[96].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[96].setRotationPoint(19.4f, 5.75f, 6.75f);
		bodyModel[96].rotateAngleZ = -0.34906584f;

		bodyModel[97] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[97].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[97].setRotationPoint(19.4f, 4.75f, 6.75f);
		bodyModel[97].rotateAngleZ = -0.34906584f;

		bodyModel[98] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[98].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[98].setRotationPoint(19.4f, 3.75f, 6.75f);
		bodyModel[98].rotateAngleZ = -0.34906584f;

		bodyModel[99] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[99].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[99].setRotationPoint(4.4f, 3.75f, 6.75f);
		bodyModel[99].rotateAngleZ = -0.34906584f;

		bodyModel[100] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[100].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[100].setRotationPoint(4.4f, 4.75f, 6.75f);
		bodyModel[100].rotateAngleZ = -0.34906584f;

		bodyModel[101] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[101].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[101].setRotationPoint(4.4f, 5.75f, 6.75f);
		bodyModel[101].rotateAngleZ = -0.34906584f;

		bodyModel[102] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[102].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[102].setRotationPoint(-10.6f, 5.75f, 6.75f);
		bodyModel[102].rotateAngleZ = -0.34906584f;

		bodyModel[103] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[103].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[103].setRotationPoint(-10.6f, 4.75f, 6.75f);
		bodyModel[103].rotateAngleZ = -0.34906584f;

		bodyModel[104] = new ModelRendererTurbo(this, 143, 15, textureX, textureY); // Box 61cp
		bodyModel[104].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0.5f, 0.5f, -0.5f, 0.5f, 0.5f, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0.5f, 0, 0.5f);
		bodyModel[104].setRotationPoint(-10.6f, 3.75f, 6.75f);
		bodyModel[104].rotateAngleZ = -0.34906584f;

		flipAll();
	}

}
