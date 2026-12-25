.class public final Lo/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lo/n0;

.field public final b:Ljava/lang/Object;

.field public final c:J

.field public final d:LE2/m;

.field public final e:LJ/j0;

.field public f:Lo/r;

.field public g:J

.field public h:J

.field public final i:LJ/j0;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lo/n0;Lo/r;JLjava/lang/Object;JLD2/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lo/k;->a:Lo/n0;

    iput-object p6, p0, Lo/k;->b:Ljava/lang/Object;

    iput-wide p7, p0, Lo/k;->c:J

    check-cast p9, LE2/m;

    iput-object p9, p0, Lo/k;->d:LE2/m;

    sget-object p2, LJ/W;->i:LJ/W;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lo/k;->e:LJ/j0;

    invoke-static {p3}, Lo/e;->f(Lo/r;)Lo/r;

    move-result-object p1

    iput-object p1, p0, Lo/k;->f:Lo/r;

    iput-wide p4, p0, Lo/k;->g:J

    const-wide/high16 p3, -0x8000000000000000L

    iput-wide p3, p0, Lo/k;->h:J

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lo/k;->i:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object v1, p0, Lo/k;->i:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lo/k;->d:LE2/m;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    return-void
.end method
