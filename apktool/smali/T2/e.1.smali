.class public final LT2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/f;


# instance fields
.field public final d:LT2/f;


# direct methods
.method public constructor <init>(LT2/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT2/e;->d:LT2/f;

    return-void
.end method


# virtual methods
.method public final collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 3

    new-instance v0, LE2/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sget-object v1, LU2/c;->b:LV2/u;

    iput-object v1, v0, LE2/w;->d:Ljava/lang/Object;

    new-instance v1, LT2/d;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v0, p1, v2}, LT2/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object p1, p0, LT2/e;->d:LT2/f;

    invoke-interface {p1, v1, p2}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
