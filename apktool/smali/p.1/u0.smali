.class public final Lp/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp/s0;


# static fields
.field public static final a:Lp/u0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lp/u0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lp/u0;->a:Lp/u0;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final b(Landroid/view/View;ZJFFZLP0/b;F)Lp/r0;
    .locals 0

    new-instance p2, Lp/t0;

    new-instance p3, Landroid/widget/Magnifier;

    invoke-direct {p3, p1}, Landroid/widget/Magnifier;-><init>(Landroid/view/View;)V

    invoke-direct {p2, p3}, Lp/t0;-><init>(Landroid/widget/Magnifier;)V

    return-object p2
.end method
