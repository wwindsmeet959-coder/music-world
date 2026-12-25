.class public final Lo0/z;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lo0/A;

.field public f:I


# direct methods
.method public constructor <init>(Lo0/A;Lw2/a;)V
    .locals 0

    iput-object p1, p0, Lo0/z;->e:Lo0/A;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iput-object p1, p0, Lo0/z;->d:Ljava/lang/Object;

    iget p1, p0, Lo0/z;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lo0/z;->f:I

    const/4 p1, 0x0

    iget-object v0, p0, Lo0/z;->e:Lo0/A;

    const-wide/16 v1, 0x0

    invoke-virtual {v0, v1, v2, p1, p0}, Lo0/A;->l(JLr/y0;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
