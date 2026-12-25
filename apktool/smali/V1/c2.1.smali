.class public final synthetic LV1/c2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:F


# direct methods
.method public synthetic constructor <init>(IF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LV1/c2;->d:I

    iput p2, p0, LV1/c2;->e:F

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lcom/ar/music/app/data/Settings;

    const-string v2, "s"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getEqualizer()Ljava/util/List;

    move-result-object v2

    invoke-static {v2}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v15

    iget v2, v0, LV1/c2;->d:I

    if-ltz v2, :cond_0

    const/4 v3, 0x5

    if-ge v2, v3, :cond_0

    const/high16 v3, 0x3f800000    # 1.0f

    iget v4, v0, LV1/c2;->e:F

    const/high16 v5, -0x40800000    # -1.0f

    invoke-static {v4, v5, v3}, LE1/b;->B(FFF)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v15, v2, v3}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_0
    const/16 v23, 0x0

    const/16 v24, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    move-object/from16 v19, v15

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const v25, 0x7dffff

    const/16 v26, 0x0

    invoke-static/range {v1 .. v26}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v1

    return-object v1
.end method
