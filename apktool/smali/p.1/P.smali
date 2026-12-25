.class public final Lp/P;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/p0;


# static fields
.field public static final r:Lp/n0;


# instance fields
.field public q:LA/J;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp/n0;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Lp/n0;-><init>(I)V

    sput-object v0, Lp/P;->r:Lp/n0;

    return-void
.end method


# virtual methods
.method public final I0(Ls0/r;)V
    .locals 1

    iget-object v0, p0, Lp/P;->q:LA/J;

    invoke-virtual {v0, p1}, LA/J;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p0}, Lu0/f;->k(Lu0/p0;)Lu0/p0;

    move-result-object v0

    check-cast v0, Lp/P;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lp/P;->I0(Ls0/r;)V

    :cond_0
    return-void
.end method

.method public final l()Ljava/lang/Object;
    .locals 1

    sget-object v0, Lp/P;->r:Lp/n0;

    return-object v0
.end method
