.class public final LC/F;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:LC/F;

.field public static final g:LC/F;

.field public static final h:LC/F;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LC/F;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LC/F;-><init>(II)V

    sput-object v0, LC/F;->f:LC/F;

    new-instance v0, LC/F;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LC/F;-><init>(II)V

    sput-object v0, LC/F;->g:LC/F;

    new-instance v0, LC/F;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LC/F;-><init>(II)V

    sput-object v0, LC/F;->h:LC/F;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LC/F;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LC/F;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ0/w;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lo/o;

    iget v0, p1, Lo/o;->a:F

    iget p1, p1, Lo/o;->b:F

    invoke-static {v0, p1}, La/a;->P(FF)J

    move-result-wide v0

    new-instance p1, Lb0/c;

    invoke-direct {p1, v0, v1}, Lb0/c;-><init>(J)V

    return-object p1

    :pswitch_1
    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    invoke-static {v0, v1}, La/a;->t0(J)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Lo/o;

    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v2

    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v0

    invoke-direct {p1, v2, v0}, Lo/o;-><init>(FF)V

    goto :goto_0

    :cond_0
    sget-object p1, LC/L;->a:Lo/o;

    :goto_0
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
