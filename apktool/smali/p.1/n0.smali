.class public final Lp/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp/a0;
.implements Lp/q0;
.implements Lc0/P;


# static fields
.field public static final e:Lp/n0;

.field public static final f:Lp/n0;


# instance fields
.field public final synthetic d:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lp/n0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lp/n0;-><init>(I)V

    sput-object v0, Lp/n0;->e:Lp/n0;

    new-instance v0, Lp/n0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lp/n0;-><init>(I)V

    sput-object v0, Lp/n0;->f:Lp/n0;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lp/n0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public b(Lu0/F;)V
    .locals 0

    invoke-virtual {p1}, Lu0/F;->c()V

    return-void
.end method

.method public c(JLP0/k;LP0/b;)Lc0/H;
    .locals 3

    iget p3, p0, Lp/n0;->d:I

    packed-switch p3, :pswitch_data_0

    sget p3, Lp/y;->a:F

    invoke-interface {p4, p3}, LP0/b;->S(F)I

    move-result p3

    int-to-float p3, p3

    new-instance p4, Lc0/F;

    new-instance v0, Lb0/d;

    neg-float v1, p3

    invoke-static {p1, p2}, Lb0/f;->e(J)F

    move-result v2

    add-float/2addr v2, p3

    invoke-static {p1, p2}, Lb0/f;->b(J)F

    move-result p1

    const/4 p2, 0x0

    invoke-direct {v0, v1, p2, v2, p1}, Lb0/d;-><init>(FFFF)V

    invoke-direct {p4, v0}, Lc0/F;-><init>(Lb0/d;)V

    return-object p4

    :pswitch_0
    sget p3, Lp/y;->a:F

    invoke-interface {p4, p3}, LP0/b;->S(F)I

    move-result p3

    int-to-float p3, p3

    new-instance p4, Lc0/F;

    new-instance v0, Lb0/d;

    neg-float v1, p3

    invoke-static {p1, p2}, Lb0/f;->e(J)F

    move-result v2

    invoke-static {p1, p2}, Lb0/f;->b(J)F

    move-result p1

    add-float/2addr p1, p3

    const/4 p2, 0x0

    invoke-direct {v0, p2, v1, v2, p1}, Lb0/d;-><init>(FFFF)V

    invoke-direct {p4, v0}, Lc0/F;-><init>(Lb0/d;)V

    return-object p4

    nop

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public d()LV/q;
    .locals 1

    sget-object v0, LV/n;->a:LV/n;

    return-object v0
.end method

.method public e(JILA/J;)J
    .locals 1

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p3, p4, LA/J;->f:Ljava/lang/Object;

    check-cast p3, Lr/w0;

    iget-object p4, p3, Lr/w0;->h:Lr/X;

    iget v0, p3, Lr/w0;->g:I

    invoke-static {p3, p4, p1, p2, v0}, Lr/w0;->a(Lr/w0;Lr/X;JI)J

    move-result-wide p1

    new-instance p3, Lb0/c;

    invoke-direct {p3, p1, p2}, Lb0/c;-><init>(J)V

    iget-wide p1, p3, Lb0/c;->a:J

    return-wide p1
.end method

.method public f(JLr/u0;Lu2/d;)Ljava/lang/Object;
    .locals 1

    new-instance v0, Lr/u0;

    iget-object p3, p3, Lr/u0;->g:Lr/w0;

    invoke-direct {v0, p3, p4}, Lr/u0;-><init>(Lr/w0;Lu2/d;)V

    iput-wide p1, v0, Lr/u0;->f:J

    sget-object p1, Lq2/y;->a:Lq2/y;

    invoke-virtual {v0, p1}, Lr/u0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    sget-object p3, Lv2/a;->d:Lv2/a;

    if-ne p2, p3, :cond_0

    return-object p2

    :cond_0
    return-object p1
.end method
