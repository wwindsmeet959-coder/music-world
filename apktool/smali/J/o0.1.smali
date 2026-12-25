.class public final LJ/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/c0;
.implements LQ2/w;


# instance fields
.field public final d:Lu2/i;

.field public final synthetic e:LJ/c0;


# direct methods
.method public constructor <init>(LJ/c0;Lu2/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LJ/o0;->d:Lu2/i;

    iput-object p1, p0, LJ/o0;->e:LJ/c0;

    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LJ/o0;->e:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final n()Lu2/i;
    .locals 1

    iget-object v0, p0, LJ/o0;->d:Lu2/i;

    return-object v0
.end method

.method public final setValue(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LJ/o0;->e:LJ/c0;

    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-void
.end method
