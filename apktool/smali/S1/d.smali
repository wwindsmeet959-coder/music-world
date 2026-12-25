.class public abstract LS1/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LP1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    new-instance v16, LP1/c;

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LV2/n;->a:LR2/d;

    iget-object v1, v0, LR2/d;->i:LR2/d;

    sget-object v4, LX2/d;->f:LX2/d;

    sget-object v5, LR1/b;->a:LR1/b;

    sget-object v6, LQ1/d;->f:LQ1/d;

    sget-object v7, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    sget-object v15, LP1/b;->f:LP1/b;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object/from16 v0, v16

    move-object v2, v4

    move-object v3, v4

    move-object v13, v15

    move-object v14, v15

    invoke-direct/range {v0 .. v15}, LP1/c;-><init>(LQ2/s;LQ2/s;LQ2/s;LQ2/s;LR1/b;LQ1/d;Landroid/graphics/Bitmap$Config;ZZLandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;LP1/b;LP1/b;LP1/b;)V

    sput-object v16, LS1/d;->a:LP1/c;

    return-void
.end method

.method public static final a(LP1/i;)Z
    .locals 4

    iget-object v0, p0, LP1/i;->g:LQ1/d;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    const/4 v3, 0x2

    if-ne v0, v3, :cond_0

    iget-object v0, p0, LP1/i;->A:LP1/d;

    iget-object v0, v0, LP1/d;->a:LQ1/h;

    if-nez v0, :cond_2

    iget-object p0, p0, LP1/i;->x:LQ1/h;

    instance-of p0, p0, LQ1/c;

    if-eqz p0, :cond_2

    goto :goto_0

    :cond_0
    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_1
    :goto_0
    move v1, v2

    :cond_2
    return v1
.end method
