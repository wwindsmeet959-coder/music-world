.class public final LK/c;
.super Lp3/l;
.source "SourceFile"


# instance fields
.field public final p:LK/D;

.field public final q:LK/D;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LK/D;

    invoke-direct {v0}, LK/D;-><init>()V

    iput-object v0, p0, LK/c;->p:LK/D;

    new-instance v0, LK/D;

    invoke-direct {v0}, LK/D;-><init>()V

    iput-object v0, p0, LK/c;->q:LK/D;

    return-void
.end method
