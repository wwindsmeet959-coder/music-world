.class public final LT2/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/O;
.implements LT2/f;
.implements LU2/q;


# instance fields
.field public final synthetic d:LT2/y;


# direct methods
.method public constructor <init>(LT2/y;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT2/A;->d:LT2/y;

    return-void
.end method


# virtual methods
.method public final collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LT2/A;->d:LT2/y;

    check-cast v0, LT2/Q;

    invoke-virtual {v0, p1, p2}, LT2/Q;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final e(Lu2/i;ILS2/a;)LT2/f;
    .locals 1

    if-ltz p2, :cond_0

    const/4 v0, 0x2

    if-ge p2, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, -0x2

    if-ne p2, v0, :cond_1

    :goto_0
    sget-object v0, LS2/a;->e:LS2/a;

    if-ne p3, v0, :cond_1

    move-object p1, p0

    goto :goto_1

    :cond_1
    invoke-static {p0, p1, p2, p3}, LT2/F;->k(LT2/B;Lu2/i;ILS2/a;)LT2/f;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LT2/A;->d:LT2/y;

    check-cast v0, LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
