.class public final Lp/w0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp/s0;


# static fields
.field public static final a:Lp/w0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lp/w0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lp/w0;->a:Lp/w0;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final b(Landroid/view/View;ZJFFZLP0/b;F)Lp/r0;
    .locals 2

    if-eqz p2, :cond_0

    new-instance p2, Lp/v0;

    new-instance p3, Landroid/widget/Magnifier;

    invoke-direct {p3, p1}, Landroid/widget/Magnifier;-><init>(Landroid/view/View;)V

    invoke-direct {p2, p3}, Lp/t0;-><init>(Landroid/widget/Magnifier;)V

    goto :goto_0

    :cond_0
    invoke-interface {p8, p3, p4}, LP0/b;->Z(J)J

    move-result-wide p2

    invoke-interface {p8, p5}, LP0/b;->E(F)F

    move-result p4

    invoke-interface {p8, p6}, LP0/b;->E(F)F

    move-result p5

    new-instance p6, Landroid/widget/Magnifier$Builder;

    invoke-direct {p6, p1}, Landroid/widget/Magnifier$Builder;-><init>(Landroid/view/View;)V

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long p1, p2, v0

    if-eqz p1, :cond_1

    invoke-static {p2, p3}, Lb0/f;->e(J)F

    move-result p1

    invoke-static {p1}, LG2/a;->H(F)I

    move-result p1

    invoke-static {p2, p3}, Lb0/f;->b(J)F

    move-result p2

    invoke-static {p2}, LG2/a;->H(F)I

    move-result p2

    invoke-virtual {p6, p1, p2}, Landroid/widget/Magnifier$Builder;->setSize(II)Landroid/widget/Magnifier$Builder;

    :cond_1
    invoke-static {p4}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_2

    invoke-virtual {p6, p4}, Landroid/widget/Magnifier$Builder;->setCornerRadius(F)Landroid/widget/Magnifier$Builder;

    :cond_2
    invoke-static {p5}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_3

    invoke-virtual {p6, p5}, Landroid/widget/Magnifier$Builder;->setElevation(F)Landroid/widget/Magnifier$Builder;

    :cond_3
    invoke-static {p9}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_4

    invoke-virtual {p6, p9}, Landroid/widget/Magnifier$Builder;->setInitialZoom(F)Landroid/widget/Magnifier$Builder;

    :cond_4
    invoke-virtual {p6, p7}, Landroid/widget/Magnifier$Builder;->setClippingEnabled(Z)Landroid/widget/Magnifier$Builder;

    invoke-virtual {p6}, Landroid/widget/Magnifier$Builder;->build()Landroid/widget/Magnifier;

    move-result-object p1

    new-instance p2, Lp/v0;

    invoke-direct {p2, p1}, Lp/t0;-><init>(Landroid/widget/Magnifier;)V

    :goto_0
    return-object p2
.end method
