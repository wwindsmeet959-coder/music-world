.class public final Lo0/x;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LQ2/B;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lo0/A;

.field public g:I


# direct methods
.method public constructor <init>(Lo0/A;Lw2/a;)V
    .locals 0

    iput-object p1, p0, Lo0/x;->f:Lo0/A;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iput-object p1, p0, Lo0/x;->e:Ljava/lang/Object;

    iget p1, p0, Lo0/x;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lo0/x;->g:I

    const/4 p1, 0x0

    iget-object v0, p0, Lo0/x;->f:Lo0/A;

    const-wide/16 v1, 0x0

    invoke-virtual {v0, v1, v2, p1, p0}, Lo0/A;->k(JLD2/e;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
