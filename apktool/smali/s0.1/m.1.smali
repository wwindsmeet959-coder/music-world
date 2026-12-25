.class public final Ls0/m;
.super Ls0/Q;
.source "SourceFile"


# instance fields
.field public final synthetic i:I


# direct methods
.method public constructor <init>(III)V
    .locals 0

    iput p3, p0, Ls0/m;->i:I

    packed-switch p3, :pswitch_data_0

    invoke-direct {p0}, Ls0/Q;-><init>()V

    invoke-static {p1, p2}, Lp3/d;->f(II)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Ls0/Q;->t0(J)V

    return-void

    :pswitch_0
    invoke-direct {p0}, Ls0/Q;-><init>()V

    invoke-static {p1, p2}, Lp3/d;->f(II)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Ls0/Q;->t0(J)V

    return-void

    :pswitch_1
    invoke-direct {p0}, Ls0/Q;-><init>()V

    invoke-static {p1, p2}, Lp3/d;->f(II)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Ls0/Q;->t0(J)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final x0(JFLD2/c;)V
    .locals 0

    return-void
.end method

.method private final y0(JFLD2/c;)V
    .locals 0

    return-void
.end method

.method private final z0(JFLD2/c;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public final q0(JFLD2/c;)V
    .locals 0

    iget p1, p0, Ls0/m;->i:I

    return-void
.end method
