.class public final synthetic LV1/e2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:Ljava/lang/Float;

.field public final synthetic e:Ljava/lang/Float;

.field public final synthetic f:Ljava/lang/Float;

.field public final synthetic g:Ljava/lang/Float;

.field public final synthetic h:Ljava/lang/Float;

.field public final synthetic i:Ljava/lang/Float;

.field public final synthetic j:Ljava/lang/Float;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/e2;->d:Ljava/lang/Float;

    iput-object p2, p0, LV1/e2;->e:Ljava/lang/Float;

    iput-object p3, p0, LV1/e2;->f:Ljava/lang/Float;

    iput-object p4, p0, LV1/e2;->g:Ljava/lang/Float;

    iput-object p5, p0, LV1/e2;->h:Ljava/lang/Float;

    iput-object p6, p0, LV1/e2;->i:Ljava/lang/Float;

    iput-object p7, p0, LV1/e2;->j:Ljava/lang/Float;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lcom/ar/music/app/data/Settings;

    const-string v2, "s"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v0, LV1/e2;->d:Ljava/lang/Float;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getGlassIntensity()F

    move-result v2

    :goto_0
    const/4 v3, 0x0

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v2, v3, v4}, LE1/b;->B(FFF)F

    move-result v5

    iget-object v2, v0, LV1/e2;->e:Ljava/lang/Float;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getFrostIntensity()F

    move-result v2

    :goto_1
    invoke-static {v2, v3, v4}, LE1/b;->B(FFF)F

    move-result v6

    iget-object v2, v0, LV1/e2;->f:Ljava/lang/Float;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getRefractionIntensity()F

    move-result v2

    :goto_2
    invoke-static {v2, v3, v4}, LE1/b;->B(FFF)F

    move-result v7

    iget-object v2, v0, LV1/e2;->g:Ljava/lang/Float;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_3

    :cond_3
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getReflectionIntensity()F

    move-result v2

    :goto_3
    invoke-static {v2, v3, v4}, LE1/b;->B(FFF)F

    move-result v8

    iget-object v2, v0, LV1/e2;->h:Ljava/lang/Float;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_4

    :cond_4
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getThicknessIntensity()F

    move-result v2

    :goto_4
    invoke-static {v2, v3, v4}, LE1/b;->B(FFF)F

    move-result v9

    iget-object v2, v0, LV1/e2;->i:Ljava/lang/Float;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_5

    :cond_5
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getAnimationSpeed()F

    move-result v2

    :goto_5
    const/high16 v10, 0x3f000000    # 0.5f

    const/high16 v11, 0x40000000    # 2.0f

    invoke-static {v2, v10, v11}, LE1/b;->B(FFF)F

    move-result v27

    iget-object v2, v0, LV1/e2;->j:Ljava/lang/Float;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_6

    :cond_6
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getPhysicsSensitivity()F

    move-result v2

    :goto_6
    invoke-static {v2, v3, v4}, LE1/b;->B(FFF)F

    move-result v10

    const v25, 0x7ffe03

    const/16 v26, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    move v4, v5

    move v5, v6

    move v6, v7

    move v7, v8

    move v8, v9

    move/from16 v9, v27

    invoke-static/range {v1 .. v26}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v1

    return-object v1
.end method
