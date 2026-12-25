.class public final Lh1/w;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lh1/a0;


# direct methods
.method public constructor <init>(Lh1/a0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/w;->e:Lh1/a0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lh1/w;

    iget-object v1, p0, Lh1/w;->e:Lh1/a0;

    invoke-direct {v0, v1, p2}, Lh1/w;-><init>(Lh1/a0;Lu2/d;)V

    iput-object p1, v0, Lh1/w;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lh1/a0;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/w;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/w;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/w;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lh1/w;->d:Ljava/lang/Object;

    check-cast p1, Lh1/a0;

    instance-of v0, p1, Lh1/c;

    if-eqz v0, :cond_0

    iget p1, p1, Lh1/a0;->a:I

    iget-object v0, p0, Lh1/w;->e:Lh1/a0;

    iget v0, v0, Lh1/a0;->a:I

    if-gt p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
