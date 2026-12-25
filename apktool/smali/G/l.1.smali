.class public final LG/l;
.super Lu0/n;
.source "SourceFile"

# interfaces
.implements Lu0/l;
.implements Lu0/b0;


# instance fields
.field public final s:Ls/i;

.field public final t:Z

.field public final u:F

.field public final v:LA/G;

.field public w:LF/y;


# direct methods
.method public constructor <init>(Ls/i;ZFLA/G;)V
    .locals 0

    invoke-direct {p0}, Lu0/n;-><init>()V

    iput-object p1, p0, LG/l;->s:Ls/i;

    iput-boolean p2, p0, LG/l;->t:Z

    iput p3, p0, LG/l;->u:F

    iput-object p4, p0, LG/l;->v:LA/G;

    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 2

    new-instance v0, LG/k;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LG/k;-><init>(LG/l;I)V

    invoke-static {p0, v0}, Lu0/f;->s(LV/p;LD2/a;)V

    return-void
.end method

.method public final M()V
    .locals 2

    new-instance v0, LG/k;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LG/k;-><init>(LG/l;I)V

    invoke-static {p0, v0}, Lu0/f;->s(LV/p;LD2/a;)V

    return-void
.end method
