.class public final Lp/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ/f;


# instance fields
.field public final a:Lp/a0;


# direct methods
.method public constructor <init>(Lp/a0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp/c0;->a:Lp/a0;

    return-void
.end method


# virtual methods
.method public final d(Lu0/F;)V
    .locals 1

    iget-object v0, p0, Lp/c0;->a:Lp/a0;

    invoke-interface {v0, p1}, Lp/a0;->b(Lu0/F;)V

    return-void
.end method
