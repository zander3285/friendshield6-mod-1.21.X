package net._zander46_.friendshield.entity.client;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.entity.custom.RknChanEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class RknChanModel extends EntityModel<RknChanRenderState> {
    public static final EntityModelLayer RKN_CHAN = new EntityModelLayer(Identifier.of(FriendShield.MOD_ID, "rkn_chan"), "main");


    private final ModelPart root;
    private final ModelPart Head;
    private final ModelPart RightTailMount;
    private final ModelPart RightTail;
    private final ModelPart RightTailOffset;
    private final ModelPart RightTail2;
    private final ModelPart RightTail3;
    private final ModelPart LeftTailMount;
    private final ModelPart LeftTail;
    private final ModelPart LeftTailOffset;
    private final ModelPart LeftTail2;
    private final ModelPart LeftTail3;
    private final ModelPart LeftSpyglassPivot;
    private final ModelPart RightSpyglassPivot;
    private final ModelPart HelmetItemPivot;
    private final ModelPart HelmetPivot;
    private final ModelPart Hair;
    private final ModelPart Eyelid;
    private final ModelPart Eyebrows;
    private final ModelPart Eyes;
    private final ModelPart Body;
    private final ModelPart LeftParrotPivot;
    private final ModelPart RightParrotPivot;
    private final ModelPart ChestplatePivot;
    private final ModelPart LeftElytra;
    private final ModelPart RightElytra;
    private final ModelPart LeggingsPivot;
    private final ModelPart Skirt;
    private final ModelPart Front;
    private final ModelPart FrontCenter;
    private final ModelPart FrontLeft;
    private final ModelPart FrontRight;
    private final ModelPart Back;
    private final ModelPart BackCenter;
    private final ModelPart BackLeft;
    private final ModelPart BackRight;
    private final ModelPart Left;
    private final ModelPart Right;
    private final ModelPart FrontLeftCorner;
    private final ModelPart FrontLeftCornerPivot;
    private final ModelPart BackLeftCorner;
    private final ModelPart BackLeftCornerPivot;
    private final ModelPart FrontRightCorner;
    private final ModelPart FrontRightCornerPivot;
    private final ModelPart BackRightCorner;
    private final ModelPart BackRightCornerPivot;
    private final ModelPart Tie;
    private final ModelPart LeftArm;
    private final ModelPart Brand;
    private final ModelPart LeftItemPivot;
    private final ModelPart LeftShoulderPivot;
    private final ModelPart RightArm;
    private final ModelPart RightItemPivot;
    private final ModelPart RightShoulderPivot;
    private final ModelPart BanHammer;
    private final ModelPart LeftLeg;
    private final ModelPart LeftLeggingPivot;
    private final ModelPart LeftBootPivot;
    private final ModelPart RightLeg;
    private final ModelPart RightLeggingPivot;
    private final ModelPart RightBootPivot;

    private final Animation walkingAnimation;
    private final Animation idlingAnimation;
    private final Animation attackingAnimation;
    private final Animation slamingAnimation;
    private final Animation spiningAnimation;
    private final Animation summoningAnimation;

    public RknChanModel(ModelPart root) {
        super(root);
        this.root = root.getChild("root");
        this.Head = this.root.getChild("Head");
        this.RightTailMount = this.Head.getChild("RightTailMount");
        this.RightTail = this.RightTailMount.getChild("RightTail");
        this.RightTailOffset = this.RightTail.getChild("RightTailOffset");
        this.RightTail2 = this.RightTailOffset.getChild("RightTail2");
        this.RightTail3 = this.RightTail2.getChild("RightTail3");
        this.LeftTailMount = this.Head.getChild("LeftTailMount");
        this.LeftTail = this.LeftTailMount.getChild("LeftTail");
        this.LeftTailOffset = this.LeftTail.getChild("LeftTailOffset");
        this.LeftTail2 = this.LeftTailOffset.getChild("LeftTail2");
        this.LeftTail3 = this.LeftTail2.getChild("LeftTail3");
        this.LeftSpyglassPivot = this.Head.getChild("LeftSpyglassPivot");
        this.RightSpyglassPivot = this.Head.getChild("RightSpyglassPivot");
        this.HelmetItemPivot = this.Head.getChild("HelmetItemPivot");
        this.HelmetPivot = this.Head.getChild("HelmetPivot");
        this.Hair = this.Head.getChild("Hair");
        this.Eyelid = this.Head.getChild("Eyelid");
        this.Eyebrows = this.Eyelid.getChild("Eyebrows");
        this.Eyes = this.Head.getChild("Eyes");
        this.Body = this.root.getChild("Body");
        this.LeftParrotPivot = this.Body.getChild("LeftParrotPivot");
        this.RightParrotPivot = this.Body.getChild("RightParrotPivot");
        this.ChestplatePivot = this.Body.getChild("ChestplatePivot");
        this.LeftElytra = this.Body.getChild("LeftElytra");
        this.RightElytra = this.Body.getChild("RightElytra");
        this.LeggingsPivot = this.Body.getChild("LeggingsPivot");
        this.Skirt = this.Body.getChild("Skirt");
        this.Front = this.Skirt.getChild("Front");
        this.FrontCenter = this.Front.getChild("FrontCenter");
        this.FrontLeft = this.Front.getChild("FrontLeft");
        this.FrontRight = this.Front.getChild("FrontRight");
        this.Back = this.Skirt.getChild("Back");
        this.BackCenter = this.Back.getChild("BackCenter");
        this.BackLeft = this.Back.getChild("BackLeft");
        this.BackRight = this.Back.getChild("BackRight");
        this.Left = this.Skirt.getChild("Left");
        this.Right = this.Skirt.getChild("Right");
        this.FrontLeftCorner = this.Skirt.getChild("FrontLeftCorner");
        this.FrontLeftCornerPivot = this.FrontLeftCorner.getChild("FrontLeftCornerPivot");
        this.BackLeftCorner = this.Skirt.getChild("BackLeftCorner");
        this.BackLeftCornerPivot = this.BackLeftCorner.getChild("BackLeftCornerPivot");
        this.FrontRightCorner = this.Skirt.getChild("FrontRightCorner");
        this.FrontRightCornerPivot = this.FrontRightCorner.getChild("FrontRightCornerPivot");
        this.BackRightCorner = this.Skirt.getChild("BackRightCorner");
        this.BackRightCornerPivot = this.BackRightCorner.getChild("BackRightCornerPivot");
        this.Tie = this.Body.getChild("Tie");
        this.LeftArm = this.root.getChild("LeftArm");
        this.Brand = this.LeftArm.getChild("Brand");
        this.LeftItemPivot = this.LeftArm.getChild("LeftItemPivot");
        this.LeftShoulderPivot = this.LeftArm.getChild("LeftShoulderPivot");
        this.RightArm = this.root.getChild("RightArm");
        this.RightItemPivot = this.RightArm.getChild("RightItemPivot");
        this.RightShoulderPivot = this.RightArm.getChild("RightShoulderPivot");
        this.BanHammer = this.RightArm.getChild("BanHammer");
        this.LeftLeg = this.root.getChild("LeftLeg");
        this.LeftLeggingPivot = this.LeftLeg.getChild("LeftLeggingPivot");
        this.LeftBootPivot = this.LeftLeg.getChild("LeftBootPivot");
        this.RightLeg = this.root.getChild("RightLeg");
        this.RightLeggingPivot = this.RightLeg.getChild("RightLeggingPivot");
        this.RightBootPivot = this.RightLeg.getChild("RightBootPivot");

        this.idlingAnimation = RknChanAnimations.IDLE.createAnimation(root);
        this.walkingAnimation = RknChanAnimations.WALKING.createAnimation(root);
        this.attackingAnimation = RknChanAnimations.ATTACK.createAnimation(root);
        this.slamingAnimation = RknChanAnimations.SLAM.createAnimation(root);
        this.spiningAnimation = RknChanAnimations.SPIN.createAnimation(root);
        this.summoningAnimation = RknChanAnimations.SUMMON.createAnimation(root);
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 24.0F, 0.0F));

        ModelPartData Head = root.addChild("Head", ModelPartBuilder.create().uv(0, 16).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.5F)), ModelTransform.origin(0.0F, -23.0F, 0.0F));

        ModelPartData RightTailMount = Head.addChild("RightTailMount", ModelPartBuilder.create().uv(56, 10).cuboid(-1.0F, -1.0F, -2.0F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F))
                .uv(45, 0).cuboid(-2.0F, -0.5F, -1.5F, 1.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, -8.0F, 2.0F, 0.0F, 0.1745F, 0.0F));

        ModelPartData cube_r1 = RightTailMount.addChild("cube_r1", ModelPartBuilder.create().uv(66, 55).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F))
                .uv(56, 55).cuboid(-0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new Dilation(0.1F)), ModelTransform.of(-0.4F, 0.4F, -0.5F, -0.7854F, 0.0F, 0.0873F));

        ModelPartData RightTail = RightTailMount.addChild("RightTail", ModelPartBuilder.create(), ModelTransform.of(-0.5F, 0.0F, -0.5F, 0.0F, -0.1745F, 0.0436F));

        ModelPartData RightTailOffset = RightTail.addChild("RightTailOffset", ModelPartBuilder.create().uv(32, 17).cuboid(-3.0F, 0.0F, -2.0F, 3.0F, 7.0F, 4.0F, new Dilation(0.0F))
                .uv(60, 17).cuboid(-3.0F, 0.0F, -2.0F, 3.0F, 7.0F, 4.0F, new Dilation(0.25F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.2618F, 0.0F));

        ModelPartData RightTail2 = RightTailOffset.addChild("RightTail2", ModelPartBuilder.create().uv(32, 0).cuboid(-1.9564F, -0.9991F, -2.5F, 4.0F, 12.0F, 5.0F, new Dilation(0.0F))
                .uv(66, 28).cuboid(-1.9564F, -0.9991F, -2.5F, 4.0F, 12.0F, 5.0F, new Dilation(0.25F)), ModelTransform.of(-2.0F, 8.0F, 0.0F, 0.0F, 0.0F, -0.0436F));

        ModelPartData RightTail3 = RightTail2.addChild("RightTail3", ModelPartBuilder.create().uv(50, 0).cuboid(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new Dilation(0.1F))
                .uv(74, 18).cuboid(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new Dilation(0.35F)), ModelTransform.of(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, -0.0873F));

        ModelPartData LeftTailMount = Head.addChild("LeftTailMount", ModelPartBuilder.create().uv(56, 10).mirrored().cuboid(-2.0F, -1.0F, -2.0F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F)).mirrored(false)
                .uv(45, 0).mirrored().cuboid(1.0F, -0.5F, -1.5F, 1.0F, 2.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(4.0F, -8.0F, 2.0F, 0.0F, -0.1745F, 0.0F));

        ModelPartData cube_r2 = LeftTailMount.addChild("cube_r2", ModelPartBuilder.create().uv(66, 55).mirrored().cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F)).mirrored(false)
                .uv(56, 55).mirrored().cuboid(-0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new Dilation(0.1F)).mirrored(false), ModelTransform.of(0.4F, 0.4F, -0.5F, -0.7854F, 0.0F, -0.0873F));

        ModelPartData LeftTail = LeftTailMount.addChild("LeftTail", ModelPartBuilder.create(), ModelTransform.of(0.5F, 0.0F, -0.5F, 0.0F, 0.1745F, -0.0436F));

        ModelPartData LeftTailOffset = LeftTail.addChild("LeftTailOffset", ModelPartBuilder.create().uv(32, 17).mirrored().cuboid(0.0F, 0.0F, -2.0F, 3.0F, 7.0F, 4.0F, new Dilation(0.0F)).mirrored(false)
                .uv(60, 17).mirrored().cuboid(0.0F, 0.0F, -2.0F, 3.0F, 7.0F, 4.0F, new Dilation(0.25F)).mirrored(false), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, -0.2618F, 0.0F));

        ModelPartData LeftTail2 = LeftTailOffset.addChild("LeftTail2", ModelPartBuilder.create().uv(32, 0).mirrored().cuboid(-2.0436F, -0.9991F, -2.5F, 4.0F, 12.0F, 5.0F, new Dilation(0.0F)).mirrored(false)
                .uv(66, 28).mirrored().cuboid(-2.0436F, -0.9991F, -2.5F, 4.0F, 12.0F, 5.0F, new Dilation(0.25F)).mirrored(false), ModelTransform.of(2.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0436F));

        ModelPartData LeftTail3 = LeftTail2.addChild("LeftTail3", ModelPartBuilder.create().uv(50, 0).mirrored().cuboid(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new Dilation(0.1F)).mirrored(false)
                .uv(74, 18).mirrored().cuboid(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new Dilation(0.35F)).mirrored(false), ModelTransform.of(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0873F));

        ModelPartData LeftSpyglassPivot = Head.addChild("LeftSpyglassPivot", ModelPartBuilder.create(), ModelTransform.origin(2.0F, -4.0F, -4.0F));

        ModelPartData RightSpyglassPivot = Head.addChild("RightSpyglassPivot", ModelPartBuilder.create(), ModelTransform.origin(-2.0F, -4.0F, -4.0F));

        ModelPartData HelmetItemPivot = Head.addChild("HelmetItemPivot", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData HelmetPivot = Head.addChild("HelmetPivot", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData Hair = Head.addChild("Hair", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -8.0F, -4.5F));

        ModelPartData cube_r3 = Hair.addChild("cube_r3", ModelPartBuilder.create().uv(20, 59).mirrored().cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.25F)).mirrored(false), ModelTransform.of(3.0F, 2.0F, 1.5F, -0.0436F, 0.0F, -0.0873F));

        ModelPartData cube_r4 = Hair.addChild("cube_r4", ModelPartBuilder.create().uv(20, 59).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F, new Dilation(0.25F)), ModelTransform.of(-3.0F, 2.0F, 1.5F, -0.0436F, 0.0F, 0.0873F));

        ModelPartData cube_r5 = Hair.addChild("cube_r5", ModelPartBuilder.create().uv(59, 28).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 1.0F, 0.0F, 0.0F, -0.1745F));

        ModelPartData Eyelid = Head.addChild("Eyelid", ModelPartBuilder.create().uv(1, 1).cuboid(-3.0F, -7.0F, -7.9F, 2.0F, 3.0F, 1.0F, new Dilation(0.0F))
                .uv(30, 41).cuboid(1.0F, -7.0F, -7.9F, 2.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 1.0F, 4.0F));

        ModelPartData Eyebrows = Eyelid.addChild("Eyebrows", ModelPartBuilder.create().uv(0, 6).cuboid(-3.0F, -0.5F, -0.25F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 6).cuboid(1.0F, -0.5F, -0.25F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -4.5F, -8.0F));

        ModelPartData Eyes = Head.addChild("Eyes", ModelPartBuilder.create().uv(24, 0).cuboid(-2.0F, -4.0F, -3.975F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
                .uv(24, 0).cuboid(1.0F, -4.0F, -3.975F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
                .uv(50, 51).cuboid(-4.0F, -5.0F, -3.95F, 8.0F, 4.0F, 0.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 1.0F, 0.0F));

        ModelPartData Body = root.addChild("Body", ModelPartBuilder.create().uv(0, 32).cuboid(-3.5F, 1.0F, -2.0F, 7.0F, 9.0F, 4.0F, new Dilation(0.0F))
                .uv(28, 28).cuboid(-3.5F, 1.0F, -2.0F, 7.0F, 9.0F, 4.0F, new Dilation(0.25F)), ModelTransform.origin(0.0F, -24.0F, 0.0F));

        ModelPartData cube_r6 = Body.addChild("cube_r6", ModelPartBuilder.create().uv(60, 0).cuboid(-2.5F, 0.0F, 0.0F, 5.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 2.0F, -2.0F, -0.3054F, 0.0F, 0.0F));

        ModelPartData cube_r7 = Body.addChild("cube_r7", ModelPartBuilder.create().uv(24, 5).cuboid(-1.0F, -0.5F, -0.5F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, 1.0F, -1.7F, 0.0F, 0.1745F, 0.2618F));

        ModelPartData cube_r8 = Body.addChild("cube_r8", ModelPartBuilder.create().uv(24, 5).mirrored().cuboid(-1.0F, -0.5F, -0.5F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(1.5F, 1.0F, -1.7F, 0.0F, -0.1745F, -0.2618F));

        ModelPartData cube_r9 = Body.addChild("cube_r9", ModelPartBuilder.create().uv(50, 43).cuboid(-1.0F, -1.5F, -2.0F, 3.0F, 4.0F, 4.0F, new Dilation(0.24F)), ModelTransform.of(-2.5F, 8.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

        ModelPartData cube_r10 = Body.addChild("cube_r10", ModelPartBuilder.create().uv(50, 43).mirrored().cuboid(-2.0F, -1.5F, -2.0F, 3.0F, 4.0F, 4.0F, new Dilation(0.24F)).mirrored(false), ModelTransform.of(2.5F, 8.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

        ModelPartData LeftParrotPivot = Body.addChild("LeftParrotPivot", ModelPartBuilder.create(), ModelTransform.origin(6.0F, 0.0F, 0.0F));

        ModelPartData RightParrotPivot = Body.addChild("RightParrotPivot", ModelPartBuilder.create(), ModelTransform.origin(-6.0F, 0.0F, 0.0F));

        ModelPartData ChestplatePivot = Body.addChild("ChestplatePivot", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData LeftElytra = Body.addChild("LeftElytra", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData RightElytra = Body.addChild("RightElytra", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData LeggingsPivot = Body.addChild("LeggingsPivot", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 12.0F, 0.0F));

        ModelPartData Skirt = Body.addChild("Skirt", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 10.0F, 0.0F));

        ModelPartData Front = Skirt.addChild("Front", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, -2.0F));

        ModelPartData FrontCenter = Front.addChild("FrontCenter", ModelPartBuilder.create(), ModelTransform.of(0.0F, 0.0F, 0.0F, -0.4363F, 0.0F, 0.0F));

        ModelPartData cube_r11 = FrontCenter.addChild("cube_r11", ModelPartBuilder.create().uv(28, 59).cuboid(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 1.0F, new Dilation(0.1F)), ModelTransform.of(0.0F, 2.0F, 0.5F, 0.0F, 3.1416F, 0.0F));

        ModelPartData FrontLeft = Front.addChild("FrontLeft", ModelPartBuilder.create(), ModelTransform.of(3.0F, 0.0F, 0.0F, -0.4363F, 0.0F, 0.0F));

        ModelPartData cube_r12 = FrontLeft.addChild("cube_r12", ModelPartBuilder.create().uv(24, 20).cuboid(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 1.5F, 0.5F, 0.0F, 3.1416F, 0.0F));

        ModelPartData FrontRight = Front.addChild("FrontRight", ModelPartBuilder.create(), ModelTransform.of(-3.0F, 0.0F, 0.0F, -0.4363F, 0.0F, 0.0F));

        ModelPartData cube_r13 = FrontRight.addChild("cube_r13", ModelPartBuilder.create().uv(24, 20).mirrored().cuboid(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.5F, 1.5F, 0.5F, 0.0F, 3.1416F, 0.0F));

        ModelPartData Back = Skirt.addChild("Back", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 2.0F));

        ModelPartData BackCenter = Back.addChild("BackCenter", ModelPartBuilder.create().uv(28, 59).cuboid(-2.0F, 0.0F, -1.0F, 4.0F, 4.0F, 1.0F, new Dilation(0.1F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.4363F, 0.0F, 0.0F));

        ModelPartData BackLeft = Back.addChild("BackLeft", ModelPartBuilder.create().uv(19, 16).mirrored().cuboid(-2.0F, 0.0F, -1.0F, 3.0F, 3.0F, 1.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(3.0F, 0.0F, 0.0F, 0.4363F, 0.0F, 0.0F));

        ModelPartData BackRight = Back.addChild("BackRight", ModelPartBuilder.create().uv(24, 20).cuboid(-1.0F, 0.0F, -1.0F, 3.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-3.0F, 0.0F, 0.0F, 0.4363F, 0.0F, 0.0F));

        ModelPartData Left = Skirt.addChild("Left", ModelPartBuilder.create().uv(10, 57).mirrored().cuboid(-1.0F, 0.0F, -2.0F, 1.0F, 3.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

        ModelPartData Right = Skirt.addChild("Right", ModelPartBuilder.create().uv(10, 57).cuboid(0.0F, 0.0F, -2.0F, 1.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

        ModelPartData FrontLeftCorner = Skirt.addChild("FrontLeftCorner", ModelPartBuilder.create(), ModelTransform.of(4.0F, 0.0F, -2.0F, -0.4363F, -0.7854F, 0.0F));

        ModelPartData FrontLeftCornerPivot = FrontLeftCorner.addChild("FrontLeftCornerPivot", ModelPartBuilder.create().uv(30, 0).cuboid(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData BackLeftCorner = Skirt.addChild("BackLeftCorner", ModelPartBuilder.create(), ModelTransform.of(4.0F, 0.0F, 2.0F, 0.4363F, 0.7854F, 0.0F));

        ModelPartData BackLeftCornerPivot = BackLeftCorner.addChild("BackLeftCornerPivot", ModelPartBuilder.create().uv(30, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData FrontRightCorner = Skirt.addChild("FrontRightCorner", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 0.0F, -2.0F, -0.4363F, 0.7854F, 0.0F));

        ModelPartData FrontRightCornerPivot = FrontRightCorner.addChild("FrontRightCornerPivot", ModelPartBuilder.create().uv(30, 0).cuboid(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData BackRightCorner = Skirt.addChild("BackRightCorner", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 0.0F, 2.0F, 0.4363F, -0.7854F, 0.0F));

        ModelPartData BackRightCornerPivot = BackRightCorner.addChild("BackRightCornerPivot", ModelPartBuilder.create().uv(30, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData Tie = Body.addChild("Tie", ModelPartBuilder.create(), ModelTransform.of(0.0F, 0.0F, -2.0F, -0.0611F, 0.0F, 0.0F));

        ModelPartData cube_r14 = Tie.addChild("cube_r14", ModelPartBuilder.create().uv(22, 32).cuboid(-1.0F, 0.0F, -0.25F, 2.0F, 8.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 0.0F, 0.0436F, 0.0F, 0.0F));

        ModelPartData LeftArm = root.addChild("LeftArm", ModelPartBuilder.create().uv(46, 13).cuboid(0.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, new Dilation(0.0F))
                .uv(0, 45).cuboid(0.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, new Dilation(0.25F)), ModelTransform.of(3.5F, -21.0F, 0.0F, 0.0F, 0.0F, -0.1745F));

        ModelPartData Brand = LeftArm.addChild("Brand", ModelPartBuilder.create().uv(24, 0).cuboid(-1.0F, -1.0F, -2.0F, 1.0F, 1.0F, 4.0F, new Dilation(0.01F))
                .uv(46, 55).cuboid(-1.0F, -4.0F, -2.0F, 1.0F, 5.0F, 4.0F, new Dilation(0.26F)), ModelTransform.origin(3.0F, 0.0F, 0.0F));

        ModelPartData LeftItemPivot = LeftArm.addChild("LeftItemPivot", ModelPartBuilder.create(), ModelTransform.origin(1.5F, 10.0F, -2.0F));

        ModelPartData LeftShoulderPivot = LeftArm.addChild("LeftShoulderPivot", ModelPartBuilder.create(), ModelTransform.origin(2.0F, -2.0F, 0.0F));

        ModelPartData RightArm = root.addChild("RightArm", ModelPartBuilder.create().uv(46, 13).mirrored().cuboid(-3.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, new Dilation(0.0F)).mirrored(false)
                .uv(0, 45).mirrored().cuboid(-3.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, new Dilation(0.25F)).mirrored(false), ModelTransform.of(-3.5F, -21.0F, 0.0F, 0.0F, 0.0F, 0.1745F));

        ModelPartData RightItemPivot = RightArm.addChild("RightItemPivot", ModelPartBuilder.create(), ModelTransform.origin(-1.5F, 10.0F, -2.0F));

        ModelPartData RightShoulderPivot = RightArm.addChild("RightShoulderPivot", ModelPartBuilder.create(), ModelTransform.origin(-2.0F, -2.0F, 0.0F));

        ModelPartData BanHammer = RightArm.addChild("BanHammer", ModelPartBuilder.create().uv(48, 90).cuboid(-1.0F, -17.0F, -1.0F, 2.0F, 17.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, 10.0F, -1.0F, 0.7418F, 0.0F, 0.0F));

        ModelPartData cube_r15 = BanHammer.addChild("cube_r15", ModelPartBuilder.create().uv(0, 69).cuboid(-5.0F, -7.0F, 0.0F, 10.0F, 10.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(1.5F, -20.0F, 7.0F, 0.0F, 3.1416F, -0.7854F));

        ModelPartData cube_r16 = BanHammer.addChild("cube_r16", ModelPartBuilder.create().uv(0, 69).mirrored().cuboid(-5.0F, -7.0F, 0.0F, 10.0F, 10.0F, 1.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(1.5F, -20.5F, -7.0F, 0.0F, 0.0F, -0.7854F));

        ModelPartData cube_r17 = BanHammer.addChild("cube_r17", ModelPartBuilder.create().uv(86, 73).cuboid(-7.0F, -8.0F, -11.0F, 8.0F, 8.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(5.0F, -21.0F, 5.0F, 0.0F, 0.0F, -0.7854F));

        ModelPartData LeftLeg = root.addChild("LeftLeg", ModelPartBuilder.create().uv(34, 41).mirrored().cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new Dilation(0.0F)).mirrored(false)
                .uv(18, 41).mirrored().cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new Dilation(0.25F)).mirrored(false)
                .uv(24, 17).mirrored().cuboid(-2.0F, 10.0F, -3.0F, 4.0F, 2.0F, 1.0F, new Dilation(0.0F)).mirrored(false)
                .uv(46, 29).mirrored().cuboid(-2.0F, 10.0F, -3.0F, 4.0F, 2.0F, 1.0F, new Dilation(0.25F)).mirrored(false), ModelTransform.origin(2.0F, -12.0F, 0.0F));

        ModelPartData LeftLeggingPivot = LeftLeg.addChild("LeftLeggingPivot", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData LeftBootPivot = LeftLeg.addChild("LeftBootPivot", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 12.0F, 0.0F));

        ModelPartData RightLeg = root.addChild("RightLeg", ModelPartBuilder.create().uv(34, 41).cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new Dilation(0.0F))
                .uv(18, 41).cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new Dilation(0.25F))
                .uv(46, 29).cuboid(-2.0F, 10.0F, -3.0F, 4.0F, 2.0F, 1.0F, new Dilation(0.25F))
                .uv(24, 17).cuboid(-2.0F, 10.0F, -3.0F, 4.0F, 2.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(-2.0F, -12.0F, 0.0F));

        ModelPartData RightLeggingPivot = RightLeg.addChild("RightLeggingPivot", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData RightBootPivot = RightLeg.addChild("RightBootPivot", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 12.0F, 0.0F));
        return TexturedModelData.of(modelData, 128, 128);
    }
    @Override
    public void setAngles(RknChanRenderState state) {
        super.setAngles(state);
        this.setHeadAngles(state.relativeHeadYaw, state.pitch);

        this.walkingAnimation.applyWalking(state.limbSwingAnimationProgress, state.limbSwingAmplitude, 2f, 2.5f);
        this.idlingAnimation.apply(state.idleAnimationState, state.age, 1f);
        this.attackingAnimation.apply(state.attackingAnimationState, state.age, 1f);
        this.slamingAnimation.apply(state.slamingAnimationState, state.age, 1f);
        this.spiningAnimation.apply(state.spiningAnimationState, state.age, 1f);
        this.summoningAnimation.apply(state.summoningAnimationState, state.age, 1f);
    }

    private void setHeadAngles(float headYaw, float headPitch) {
        headYaw = MathHelper.clamp(headYaw, -30.0F, 30.0F);
        headPitch = MathHelper.clamp(headPitch, -25.0F, 45.0F);

        this.Head.yaw = headYaw * 0.017453292F;
        this.Head.pitch = headPitch * 0.017453292F;
    }

}
