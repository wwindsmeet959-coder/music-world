.class public final Lh1/o;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LQ2/B;


# direct methods
.method public constructor <init>(LQ2/B;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/o;->d:LQ2/B;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 1

    new-instance p1, Lh1/o;

    iget-object v0, p0, Lh1/o;->d:LQ2/B;

    invoke-direct {p1, v0, p2}, Lh1/o;-><init>(LQ2/B;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LT2/g;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/o;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/o;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lh1/o;->d:LQ2/B;

    invoke-virtual {p1}, LQ2/f0;->start()Z

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
