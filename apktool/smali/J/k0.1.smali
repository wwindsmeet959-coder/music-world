.class public final LJ/k0;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LJ/l0;

.field public e:LD2/c;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LJ/l0;

.field public h:I


# direct methods
.method public constructor <init>(LJ/l0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LJ/k0;->g:LJ/l0;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LJ/k0;->f:Ljava/lang/Object;

    iget p1, p0, LJ/k0;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LJ/k0;->h:I

    iget-object p1, p0, LJ/k0;->g:LJ/l0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LJ/l0;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
