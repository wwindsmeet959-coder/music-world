.class public final Ls/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LT2/E;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LS2/a;->e:LS2/a;

    const/16 v1, 0x10

    const/4 v2, 0x0

    invoke-static {v2, v1, v0}, LT2/F;->a(IILS2/a;)LT2/E;

    move-result-object v0

    iput-object v0, p0, Ls/i;->a:LT2/E;

    return-void
.end method


# virtual methods
.method public final a(Ls/h;Lw2/c;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Ls/i;->a:LT2/E;

    invoke-virtual {v0, p1, p2}, LT2/E;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final b(Ls/h;)V
    .locals 1

    iget-object v0, p0, Ls/i;->a:LT2/E;

    invoke-virtual {v0, p1}, LT2/E;->j(Ljava/lang/Object;)Z

    return-void
.end method
