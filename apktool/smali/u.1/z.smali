.class public abstract Lu/z;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:Lu/o;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    const/4 v0, 0x1

    int-to-float v0, v0

    sput v0, Lu/z;->a:F

    new-instance v6, Lu/x;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    sget-object v13, Lr2/t;->d:Lr2/t;

    sget-object v17, Lr/T;->d:Lr/T;

    sget-object v0, Lu2/j;->d:Lu2/j;

    invoke-static {v0}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object v9

    invoke-static {}, LE1/b;->b()LP0/c;

    move-result-object v10

    const/16 v0, 0xf

    const/4 v1, 0x0

    invoke-static {v1, v1, v0}, Lp3/l;->e(III)J

    move-result-wide v11

    new-instance v0, Lu/o;

    move-object v1, v0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v19, 0x0

    invoke-direct/range {v1 .. v19}, Lu/o;-><init>(Lu/p;IZFLs0/I;FZLV2/c;LP0/b;JLjava/util/List;IIILr/T;II)V

    sput-object v0, Lu/z;->b:Lu/o;

    return-void
.end method

.method public static final a(LJ/p;)Lu/w;
    .locals 7

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/Object;

    sget-object v2, Lu/w;->x:LA/A;

    invoke-virtual {p0, v0}, LJ/p;->e(I)Z

    move-result v3

    invoke-virtual {p0, v0}, LJ/p;->e(I)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {p0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_0

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_1

    :cond_0
    new-instance v4, Lu/y;

    invoke-direct {v4, v0, v0}, Lu/y;-><init>(II)V

    invoke-virtual {p0, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v5, 0x0

    const/4 v6, 0x4

    move-object v4, p0

    invoke-static/range {v1 .. v6}, Lp3/l;->Z([Ljava/lang/Object;LA/A;LD2/a;LJ/p;II)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lu/w;

    return-object p0
.end method
