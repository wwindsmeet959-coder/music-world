.class public final LU2/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# instance fields
.field public final d:LS2/r;


# direct methods
.method public constructor <init>(LS2/r;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU2/x;->d:LS2/r;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LU2/x;->d:LS2/r;

    check-cast v0, LS2/q;

    iget-object v0, v0, LS2/q;->g:LS2/e;

    invoke-interface {v0, p1, p2}, LS2/t;->m(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
