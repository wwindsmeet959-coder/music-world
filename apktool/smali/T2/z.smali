.class public final LT2/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/B;
.implements LT2/f;
.implements LU2/q;


# instance fields
.field public final synthetic d:LT2/E;


# direct methods
.method public constructor <init>(LT2/E;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT2/z;->d:LT2/E;

    return-void
.end method


# virtual methods
.method public final collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LT2/z;->d:LT2/E;

    invoke-virtual {v0, p1, p2}, LT2/E;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final e(Lu2/i;ILS2/a;)LT2/f;
    .locals 0

    invoke-static {p0, p1, p2, p3}, LT2/F;->k(LT2/B;Lu2/i;ILS2/a;)LT2/f;

    move-result-object p1

    return-object p1
.end method
